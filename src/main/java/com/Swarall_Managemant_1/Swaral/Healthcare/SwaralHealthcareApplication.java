package com.Swarall_Managemant_1.Swaral.Healthcare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.Swarall_Managemant_1.Swaral.Healthcare.repository")
@EntityScan(basePackages = "com.Swarall_Managemant_1.Swaral.Healthcare.Entity")
public class SwaralHealthcareApplication {
    public static void main(String[] args) {
        SpringApplication.run(SwaralHealthcareApplication.class, args);
    }
}
