package com.rafadev.eventhub;


import com.rafadev.eventhub.ui.Menu;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@RequiredArgsConstructor
public class EventhubApplication implements CommandLineRunner {
    private final Menu menu;


    public static void main(String[] args) {
        SpringApplication.run(EventhubApplication.class, args);
    }


    @Override
    public void run(String... args) {
        menu.start();
    }
}