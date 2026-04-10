package ru.tbank.interview.vova;

import org.springframework.boot.SpringApplication;

public class TestInterviewVova2026Application {

  public static void main(String[] args) {
    SpringApplication.from(InventoryApplication::main)
        .with(TestcontainersConfiguration.class).run(args);
  }

}
