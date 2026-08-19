package com.example.bai2_it213_ss06;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.function.Function;

@SpringBootApplication
public class AiIntergrationSession06Application implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AiIntergrationSession06Application.class);
    private final ApplicationContext applicationContext;

    public AiIntergrationSession06Application(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    public static void main(String[] args) {
        SpringApplication.run(AiIntergrationSession06Application.class, args);
    }

    @Override
    public void run(String... args) {
        boolean beanExists = applicationContext.containsBean("bankTransferTool");
        Object bean = applicationContext.getBean("bankTransferTool");
        log.info("Registered Bean 'bankTransferTool': {}", beanExists);
        log.info("Bean instance of Function: {}", bean instanceof Function);
    }
}