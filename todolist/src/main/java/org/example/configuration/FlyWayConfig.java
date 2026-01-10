package org.example.configuration;

import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 10.01.2026
 */
@Configuration
public class FlyWayConfig {
    @Bean
    public Flyway flyWay() {
        return Flyway.configure()
                .locations("classpath:db/migration")
                .load();
    }
}
