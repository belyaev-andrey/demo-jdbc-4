package org.test.demojdbc4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jdbc.core.dialect.JdbcDialect;
import org.springframework.data.jdbc.core.dialect.JdbcPostgresDialect;

@SpringBootApplication
public class DemoJdbc4Application {

    public static void main(String[] args) {
        SpringApplication.run(DemoJdbc4Application.class, args);
    }

    @Bean
    public JdbcDialect jdbcDialect() {
        return new JdbcPostgresDialect();
    }

}
