package io.lionpa.cathour;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CatHourApplication {

    public static void main(String[] args) {
        SpringApplication.run(CatHourApplication.class, args);
    }

}
