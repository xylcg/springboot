package com.tanghui.run;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@MapperScan("com.tanghui.mapper")
@EnableAspectJAutoProxy // 开启AOP
public class SsmIntegrateApplication {
    public static void main(String[] args) {
        SpringApplication.run(SsmIntegrateApplication.class, args);
    }
}