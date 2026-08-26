package com.secureauth;

import com.secureauth.config.EnvConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecureAuthApplication {

    public static void main(String[] args) {
        EnvConfig.load();
        SpringApplication.run(SecureAuthApplication.class, args);
    }

}
