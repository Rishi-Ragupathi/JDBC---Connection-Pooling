package com.bank.datasource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public class HikariDataSourceFactory {

  public static DataSource create() {
    HikariConfig config = new HikariConfig();

    config.setJdbcUrl("jdbc:mysql://localhost:3307/bank_db");
    config.setUsername("root");
    config.setPassword("123456");

    config.setMaximumPoolSize(5);
    config.setMinimumIdle(2);

    return new HikariDataSource(config);
  }
}