package org.example.block3commandlinerunner;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class ClaseInicial {
    @PostConstruct
    public void saludar(){
        System.out.println("Hola desde la clase inicial!");
    }
}
