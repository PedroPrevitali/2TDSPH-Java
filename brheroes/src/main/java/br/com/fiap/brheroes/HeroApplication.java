package br.com.fiap.brheroes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class HeroApplication {

    record HealthStatus(String status, String message){}

    public static void main(String[] args) {
        SpringApplication.run(HeroApplication.class, args);
    }

    @GetMapping("/")
    public HealthStatus healthCheck(){
        return new HealthStatus("OK","Tudo certo!");
    }
}

