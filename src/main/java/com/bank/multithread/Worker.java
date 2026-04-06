package com.bank.multithread;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Worker implements Runnable {

  private final DataSource dataSource;

  public Worker(DataSource dataSource) {
    this.dataSource = dataSource;
  }

  @Override
  public void run() {
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement("SELECT SLEEP(2)")) {

      ps.execute();
      System.out.println(Thread.currentThread().getName() + " finished");

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}