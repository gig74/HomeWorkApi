package ru.productstar.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.productstar.api.config.SSLConfig;

@SpringBootApplication
public class HomeWorkApiApplication {

    public static void main(String[] args) {

        // Настройка SSL для RMI
        SSLConfig.setupServerSSL();

        SpringApplication.run(HomeWorkApiApplication.class, args);
    }

}
