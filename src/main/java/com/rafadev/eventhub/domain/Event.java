package com.rafadev.eventhub.domain;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {
    private String id;              // E-xxxxxxxx

    @NotBlank
    private String nome;

    @NotBlank
    private String endereco;

    private Categoria categoria;

    // horário de início (sempre assumiremos duração padrão via AppProps)
    private LocalDateTime horario;

    private String descricao;
}
