package com.rafadev.eventhub.persistence;

import com.rafadev.eventhub.config.AppProps;
import com.rafadev.eventhub.domain.Categoria;
import com.rafadev.eventhub.domain.Event;
import com.rafadev.eventhub.domain.User;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Armazena os dados em memória + faz carga/salvamento atômico em arquivo texto.
 * Formato:
 * [USERS]\nuserId|nome|email|cidade\n...
 * [EVENTS]\neventId|nome|endereco|categoria|horarioISO|descricao\n...
 * [ATTENDANCE]\nuserId|eventId\n...
 */
@Component
@RequiredArgsConstructor
public class FileStore {
    private final AppProps props;

    @Getter private final Map<UUID, User> users = new ConcurrentHashMap<>();
    @Getter private final Map<String, Event> events = new ConcurrentHashMap<>();
    // participações: usuário -> conjunto de ids de eventos
    @Getter private final Map<UUID, Set<String>> attendance = new ConcurrentHashMap<>();

    private Path dataPath() { return Paths.get(props.getDataFile()); }

    @PostConstruct
    public synchronized void load() {
        Path path = dataPath();
        if (!Files.exists(path)) return;
        String section = "";
        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                if (line.startsWith("[")) { section = line; continue; }
                String[] p = line.split("\\|", -1);
                switch (section) {
                    case "[USERS]" -> {
                        if (p.length >= 4) {
                            UUID id = UUID.fromString(p[0]);
                            users.put(id, User.builder()
                                    .id(id)
                                    .nome(p[1])
                                    .email(p[2])
                                    .cidade(p[3])
                                    .build());
                        }
                    }
                    case "[EVENTS]" -> {
                        if (p.length >= 6) {
                            Event e = Event.builder()
                                    .id(p[0])
                                    .nome(p[1])
                                    .endereco(p[2])
                                    .categoria(Categoria.valueOf(p[3]))
                                    .horario(LocalDateTime.parse(p[4]))
                                    .descricao(p[5])
                                    .build();
                            events.put(e.getId(), e);
                        }
                    }
                    case "[ATTENDANCE]" -> {
                        if (p.length >= 2) {
                            UUID uid = UUID.fromString(p[0]);
                            String eid = p[1];
                            attendance.computeIfAbsent(uid, k -> ConcurrentHashMap.newKeySet()).add(eid);
                        }
                    }
                    default -> {}
                }
            }
        } catch (Exception e) {
            System.err.println("[WARN] Falha ao ler arquivo de dados: " + e.getMessage());
        }
    }

    @PreDestroy
    public synchronized void saveOnShutdown() { save(); }

    public synchronized void save() {
        Path path = dataPath();
        try {
            if (path.getParent() != null && !Files.exists(path.getParent()))
                Files.createDirectories(path.getParent());
            Path tmp = Paths.get(path.toString() + ".tmp");
            try (BufferedWriter bw = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
                bw.write("[USERS]\n");
                for (User u : users.values()) {
                    bw.write(String.join("|",
                            u.getId().toString(),
                            safe(u.getNome()),
                            safe(u.getEmail()),
                            safe(u.getCidade())));
                    bw.write('\n');
                }
                bw.write("\n[EVENTS]\n");
                for (Event e : events.values()) {
                    bw.write(String.join("|",
                            safe(e.getId()),
                            safe(e.getNome()),
                            safe(e.getEndereco()),
                            e.getCategoria().name(),
                            e.getHorario().toString(),
                            safe(e.getDescricao())));
                    bw.write('\n');
                }
                bw.write("\n[ATTENDANCE]\n");
                for (Map.Entry<UUID, Set<String>> en : attendance.entrySet()) {
                    for (String evId : en.getValue()) {
                        bw.write(en.getKey().toString() + '|' + evId + '\n');
                    }
                }
            }
            Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (Exception e) {
            System.err.println("[ERROR] Falha ao salvar arquivo de dados: " + e.getMessage());
        }
    }

    private static String safe(String s) { return s == null ? "" : s.replace("|", "/"); }
}