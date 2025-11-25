package com.xiaosa.crud27;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableScheduling
@MapperScan("com.xiaosa.crud27.mapper")
@EnableAsync
public class Crud27Application {

    public static void main(String[] args) {
        SpringApplication.run(Crud27Application.class, args);
    }

}
