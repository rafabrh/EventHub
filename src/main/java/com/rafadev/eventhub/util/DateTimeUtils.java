package com.rafadev.eventhub.util;

import lombok.experimental.UtilityClass;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@UtilityClass
public class DateTimeUtils {

    // Único formato aceito no console (padronizado)
    private static final DateTimeFormatter HUMAN = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /** Retorna o formatter humano (útil se precisar em outro lugar) */
    public static DateTimeFormatter humanFormatter() {
        return HUMAN;
    }

    /** Faz parse de "yyyy-MM-dd HH:mm" -> LocalDateTime, com mensagem de erro clara */
    public static LocalDateTime parseHuman(String input) {
        try {
            return LocalDateTime.parse(input.trim(), HUMAN);
        } catch (Exception e) {
            throw new IllegalArgumentException("Data/hora inválida. Use o formato: yyyy-MM-dd HH:mm (ex: 2025-09-01 20:00)");
        }
    }

    /** Formata LocalDateTime no padrão humano */
    public static String fmtHuman(LocalDateTime dt) {
        return dt.format(HUMAN);
    }

    /** Conveniência: now() com timezone explícito (quando for relevante) */
    public static LocalDateTime now(String timezone) {
        return LocalDateTime.now(ZoneId.of(timezone));
    }
}