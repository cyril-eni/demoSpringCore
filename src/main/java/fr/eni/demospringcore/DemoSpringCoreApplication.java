package fr.eni.demospringcore;

import fr.eni.demospringcore.bo.Violon;
import fr.eni.demospringcore.bo.ViolonElectrique;
import fr.eni.demospringcore.bo.Violoniste;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("beans.xml")
public class DemoSpringCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoSpringCoreApplication.class, args);

        Violoniste violoniste1 = new Violoniste(new Violon());
        violoniste1.jouer();

        Violoniste violoniste2 = new Violoniste(new ViolonElectrique());
        violoniste2.jouer();
    }

}
