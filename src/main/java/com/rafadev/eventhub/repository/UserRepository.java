package com.rafadev.eventhub.repository;

import com.rafadev.eventhub.persistence.FileStore;
import com.rafadev.eventhub.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class UserRepository {
    private final FileStore store;

    public synchronized User save(User u) {
        store.getUsers().put(u.getId(), u);
        store.save();
        return u;
    }

    public Optional<User> findById(UUID id) {
        return Optional.ofNullable(store.getUsers().get(id));
    }

    public List<User> findAll() {
        return store.getUsers().values().stream()
                .sorted(Comparator.comparing(User::getNome, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }
}