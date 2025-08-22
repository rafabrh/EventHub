package com.rafadev.eventhub.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Getter
@Component
public class AppProps {
    @Value("${app.data-file:events.data}")
    private String dataFile;

    @Value("${app.event.duration-minutes:120}")
    private int durationMinutes;

    @Value("${app.timezone:America/Sao_Paulo}")
    private String timezone;
}