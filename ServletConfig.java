package com.example.demo;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServletConfig {
    @Bean
    public ServletRegistrationBean<OrdenarServlet> ordenarServlet() {
        return new ServletRegistrationBean<>(new OrdenarServlet(), "/ordenar");
    }
}
