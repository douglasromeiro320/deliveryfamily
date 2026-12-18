package com.deliveryfamily;

import org.springframework.boot.SpringApplication;

public class TestDeliveryfamilyApplication {

    public static void main(String[] args) {
        SpringApplication.from(DeliveryfamilyApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
