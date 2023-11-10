package com.lipalater.loan;

import com.lipalater.loan.api.version.EnableApiVersioning;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Spring Boot Starter
 *
 * @author Tony Xia
 */
@EnableApiVersioning
@SpringBootApplication(scanBasePackages = {"com.lipalater.loan"})
@EnableJpaAuditing
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
