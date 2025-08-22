package com.rafadev.eventhub.service;

import com.rafadev.eventhub.domain.User;
import com.rafadev.eventhub.repository.UserRepository;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repo;
    private final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
    private final Validator validator = factory.getValidator();

    public User register(String nome, String email, String cidade) {
        User u = User.builder()
                .id(UUID.randomUUID())
                .nome(nome == null ? "" : nome.trim())
                .email(email == null ? "" : email.trim())
                .cidade(cidade == null ? "" : cidade.trim())
                .build();
        var violations = validator.validate(u);
        if (!violations.isEmpty()) throw new IllegalArgumentException(violations.iterator().next().getMessage());
        return repo.save(u);
    }

    public List<User> listAll() { return repo.findAll(); }

    public User findById(UUID id) { return repo.findById(id).orElse(null); }
}