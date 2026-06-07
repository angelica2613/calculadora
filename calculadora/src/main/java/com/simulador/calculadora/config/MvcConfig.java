package com.simulador.calculadora.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Aquí se define: Cuando entres a http://localhost:8080/ te manda a cliente.html
        registry.addViewController("/").setViewName("forward:/cliente.html");
        registry.addViewController("/admin").setViewName("forward:/admin.html");
    }
}