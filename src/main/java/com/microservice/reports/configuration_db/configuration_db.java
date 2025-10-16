package com.microservice.reports.configuration_db;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;

public class configuration_db {

    @Value("${spring.datasource.username}")
    private String mysqlUsername;
    @Value("${spring.datasource.password}")
    private String mysqlPassword;
    @Value("${spring.datasource.url}")
    private String mysqlUrl;

    @Bean("mysql")
    public DataSource createMysqlDatasource() {

        HikariConfig config = new HikariConfig();
        config.setUsername(mysqlUsername);
        config.setPassword(mysqlPassword);
        config.setJdbcUrl(mysqlUrl);

        return new HikariDataSource(config);

    }
}
