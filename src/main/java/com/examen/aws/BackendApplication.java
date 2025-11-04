// src/main/java/com/examen/aws/BackendApplication.java
package com.examen.aws;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@CrossOrigin(origins = "*") // permite CORS para el frontend
public class BackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }

    @GetMapping("/api/mensaje")
    public String mensaje() {
        return "{\"mensaje\": \"Hola desde el backend Java Spring Boot!\"}";
    }
}
