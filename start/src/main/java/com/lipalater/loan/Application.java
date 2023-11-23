package com.lipalater.loan;

import com.lipalater.loan.api.version.EnableApiVersioning;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Spring Boot Starter
 *
 * @author Tony Xia
 */
@EnableApiVersioning
@EnableJpaAuditing
@EnableCaching
@SpringBootApplication(scanBasePackages = {"com.lipalater.loan"})
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
