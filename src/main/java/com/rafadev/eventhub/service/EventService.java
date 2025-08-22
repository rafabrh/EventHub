package com.rafadev.eventhub.service;

import com.rafadev.eventhub.config.AppProps;
import com.rafadev.eventhub.domain.Categoria;
import com.rafadev.eventhub.domain.Event;
import com.rafadev.eventhub.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository repo;
    private final AppProps props;

    public Event create(String nome, String endereco, Categoria categoria, LocalDateTime horario, String descricao) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório");
        if (endereco == null || endereco.isBlank()) throw new IllegalArgumentException("Endereço obrigatório");
        if (categoria == null) throw new IllegalArgumentException("Categoria obrigatória");
        if (horario == null) throw new IllegalArgumentException("Horário obrigatório");

        String id = "E-" + UUID.randomUUID().toString().substring(0, 8);
        Event e = Event.builder()
                .id(id)
                .nome(nome.trim())
                .endereco(endereco.trim())
                .categoria(categoria)
                .horario(horario)
                .descricao(descricao == null ? "" : descricao.trim())
                .build();
        return repo.save(e);
    }

    public List<Event> listAllSorted() {
        return repo.findAll().stream()
                .sorted(Comparator.comparing(Event::getHorario))
                .collect(Collectors.toList());
    }

    public List<Event> listByCategory(Categoria c) {
        return repo.findAll().stream()
                .filter(e -> e.getCategoria() == c)
                .sorted(Comparator.comparing(Event::getHorario))
                .collect(Collectors.toList());
    }

    public List<Event> listOngoing(LocalDateTime now) {
        int dur = props.getDurationMinutes();
        return repo.findAll().stream()
                .filter(e -> !e.getHorario().plusMinutes(dur).isBefore(now) && !e.getHorario().isAfter(now))
                .sorted(Comparator.comparing(Event::getHorario))
                .collect(Collectors.toList());
    }

    public List<Event> listUpcoming(LocalDateTime now) {
        return repo.findAll().stream()
                .filter(e -> !e.getHorario().isBefore(now))
                .sorted(Comparator.comparing(Event::getHorario))
                .collect(Collectors.toList());
    }

    public List<Event> listPast(LocalDateTime now) {
        int dur = props.getDurationMinutes();
        return repo.findAll().stream()
                .filter(e -> e.getHorario().plusMinutes(dur).isBefore(now))
                .sorted(Comparator.comparing(Event::getHorario))
                .collect(Collectors.toList());
    }

    public ZoneId zone() { return ZoneId.of(props.getTimezone()); }
}
