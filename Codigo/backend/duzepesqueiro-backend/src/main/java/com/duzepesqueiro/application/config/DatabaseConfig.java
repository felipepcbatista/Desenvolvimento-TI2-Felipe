package com.duzepesqueiro.application.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.duzepesqueiro.domain")
@EnableTransactionManagement
public class DatabaseConfig {
    // Esta classe ativa o gerenciamento do JPA e das transações.
    // Se futuramente quiser customizar beans ou propriedades do banco, é aqui que faz.
}
