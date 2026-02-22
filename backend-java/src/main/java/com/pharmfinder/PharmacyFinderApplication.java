package com.pharmfinder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication; // it tells spring : this is the main configuration class, start scanning and configure the class from here! 

@SpringBootApplication
public class PharmacyFinderApplication {

    public static void main(String[] args) {
        SpringApplication.run(PharmacyFinderApplication.class, args);
    }
}
