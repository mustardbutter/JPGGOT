package org.mustardbutter.jpggot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JpggotApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpggotApplication.class, args);
        ConfigReader.initialConfig();
        ApiPreference.readApiKeys();
        ThreadInitialize.initThreads();
    }
}
