package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class BannerConsumerAppApplication {

    @Value("${banner.custom.message:No message found}")
    private String bannerMessage;

    public static void main(String[] args) {
        SpringApplication.run(BannerConsumerAppApplication.class, args);
    }

    @PostConstruct
    public void printBannerMessage() {
        System.out.println("Loaded Banner Message from application.properties: " + bannerMessage);
    }
}
