package com.rafadev.eventhub.service;

import com.rafadev.eventhub.persistence.FileStore;
import com.rafadev.eventhub.domain.Event;
import com.rafadev.eventhub.repository.EventRepository;
import com.rafadev.eventhub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AttendanceService {
    private final FileStore store;
    private final UserRepository userRepo;
    private final EventRepository eventRepo;

    public void confirm(UUID userId, String eventId) {
        userRepo.findById(userId).orElseThrow(() -> new IllegalArgumentException("Usuário inexistente"));
        Event e = eventRepo.findById(eventId).orElseThrow(() -> new IllegalArgumentException("Evento inexistente"));
        store.getAttendance().computeIfAbsent(userId, k -> Collections.synchronizedSet(new HashSet<>())).add(e.getId());
        store.save();
    }

    public void cancel(UUID userId, String eventId) {
        Set<String> set = store.getAttendance().get(userId);
        if (set != null) {
            set.remove(eventId);
            store.save();
        }
    }

    public List<Event> listForUser(UUID userId) {
        Set<String> ids = store.getAttendance().getOrDefault(userId, Set.of());
        List<Event> list = new ArrayList<>();
        for (String id : ids) {
            eventRepo.findById(id).ifPresent(list::add);
        }
        list.sort(Comparator.comparing(Event::getHorario));
        return list;
    }
}