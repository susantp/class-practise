package com.techbizz.westminster.classpractise.demo.productapi.config;

import com.techbizz.westminster.classpractise.demo.productapi.DatabaseProductRepository;
import com.techbizz.westminster.classpractise.demo.productapi.InMemoryProductRepository;
import com.techbizz.westminster.classpractise.demo.productapi.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class RepositoryConfig {

    @Bean
    public ProductRepository productRepository(
            @Value("${product-repository.type}") String type,
            JdbcTemplate jdbcTemplate
    ) {

        return switch (type) {
            case "in-memory" -> new InMemoryProductRepository();
            case "database" -> new DatabaseProductRepository(jdbcTemplate);
            default -> throw new IllegalArgumentException("Unknown repository type: " + type);
        };
    }
}
