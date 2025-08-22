package com.rafadev.eventhub.domain;

public enum Categoria {
    FESTA, ESPORTE, SHOW, TECNOLOGIA, RELIGIOSO, OUTROS;

    public static Categoria fromMenuIndex(int i) {
        if (i < 1 || i > values().length) throw new IllegalArgumentException("Índice de categoria inválido");
        return values()[i - 1];
    }
}