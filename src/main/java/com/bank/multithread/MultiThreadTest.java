package com.bank.multithread;

import com.bank.datasource.HikariDataSourceFactory;

import javax.sql.DataSource;

public class MultiThreadTest {

  public static void main(String[] args) throws InterruptedException {

    int threadCount = 5;

    DataSource ds = HikariDataSourceFactory.create();

    Thread[] threads = new Thread[threadCount];

    long start = System.currentTimeMillis();

    for (int i = 0; i < threadCount; i++) {
      threads[i] = new Thread(new Worker(ds), "Thread-" + i);
      threads[i].start();
    }

    for (Thread t : threads) {
      t.join();
    }

    long end = System.currentTimeMillis();

    System.out.println("Total time: " + (end - start) + " ms");
  }
}