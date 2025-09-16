package com.epam.springinternalizationdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

@SpringBootApplication
public class SpringInternalizationDemoApplication {


    public static void main(String[] args) {
        SpringApplication.run(SpringInternalizationDemoApplication.class, args);
    }
}
