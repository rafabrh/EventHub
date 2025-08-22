package com.rafadev.eventhub.repository;

import com.rafadev.eventhub.persistence.FileStore;
import com.rafadev.eventhub.domain.Event;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@RequiredArgsConstructor
public class EventRepository {
    private final FileStore store;

    public synchronized Event save(Event e) {
        store.getEvents().put(e.getId(), e);
        store.save();
        return e;
    }

    public Optional<Event> findById(String id) { return Optional.ofNullable(store.getEvents().get(id)); }

    public List<Event> findAll() { return new ArrayList<>(store.getEvents().values()); }

    public synchronized void delete(String id) {
        store.getEvents().remove(id);
        // também remover da presença de usuários
        store.getAttendance().values().forEach(set -> set.remove(id));
        store.save();
    }
}