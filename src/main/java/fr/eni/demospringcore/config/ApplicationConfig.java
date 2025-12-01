package fr.eni.demospringcore.config;

import fr.eni.demospringcore.service.HelloService;
import fr.eni.demospringcore.service.impl.HelloServiceImpl1;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class ApplicationConfig {
    /**
     * On va créer un bean de type HelloService dans le contexte Spring
     * Ce bean pourra être injecté comme si il avait été créé avec @Service
     */

    @Profile("prod")
    public HelloService helloService() {
        return new HelloServiceImpl1();
    }
}