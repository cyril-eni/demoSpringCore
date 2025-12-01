package fr.eni.demospringcore.service.impl;

import fr.eni.demospringcore.service.HelloService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/**
 * @Service : une instance de HelloServiceImpl1 va etre disponible dans le contexte Spring
 */
@Service
@Profile("dev")
public class HelloServiceImpl1 implements HelloService {

    @Override
    public String sayHello() {
        return "Hello from HelloServiceImpl1";
    }
}
