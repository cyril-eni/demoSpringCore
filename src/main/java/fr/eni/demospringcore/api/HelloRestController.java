package fr.eni.demospringcore.api;

import fr.eni.demospringcore.service.HelloService;
import fr.eni.demospringcore.service.impl.HelloServiceImpl1;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @RestController : rendre disponible une instance de cette classe comme un controlleur REST
 * => On va pouvoir effectuer des requêtes HTTP sur les méthodes de cette classe
 */
@RestController
@Scope("session")
public class HelloRestController {

    int nbRequetes = 0;

    /**
     * Je référence mon service SANS spécifier l'implémentation que j'utilise
     * => C'est Spring qui va faire l'injection de dépendance
     */
    //@Autowired // @Autowired : Spring va injecter le bean de type HelloService qu'il trouve dans son contexte
    private HelloService helloService;

    /**
     * on peut remplacer ce code par l'annotation Lombok sur la classe : @AllArgsConstructor
     * Spring va injecter AUTOMATIQUEMENT (sans besoin d'Autowired) les arguments
     */
    public HelloRestController(HelloService helloService) {
        this.helloService = helloService;
    }

    /**
     * @GetMapping("/hello") : va permettre d'accéder à cette méthode
     * via une requête HTTP de type GET sur le chemin "/hello" de notre application Spring Boot
     */
    @GetMapping("/hello")
    public String getGello(){
        // nbRequetes++;
        // return "nbRequetes : "  + nbRequetes;
        return helloService.sayHello();
    }
}
