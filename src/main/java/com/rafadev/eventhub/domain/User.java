package com.rafadev.eventhub.domain;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private UUID id;

    @NotBlank
    private String nome;

    @Email
    private String email;

    @NotBlank
    private String cidade;
}
