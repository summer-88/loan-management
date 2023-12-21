package com.lipalater.loan.batch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class LipalaterBatchApplication {

    public static void main(String[] args) {
        SpringApplication.run(LipalaterBatchApplication.class);
    }
}
