package org.example.block3commandlinerunner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TerceraClase implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Soy la tercera clase!");

        if (args.length == 0) {
            System.out.println("No se han pasado parámetros.");
        } else {
            System.out.println("Parámetros recibidos:");
            for (String arg : args) {
                System.out.println(" - " + arg);
            }
        }
    }
}
