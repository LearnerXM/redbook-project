package com.judecodes.redbook;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@MapperScan("com.judecodes.redbook.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
public class RedBookApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedBookApplication.class, args);
    }

}
