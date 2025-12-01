package fr.eni.demospringcore.bo;

public class ViolonElectrique extends Violon {
    @Override
    public void jouer() {
        System.out.println("Je suis un Violon électrique");
    }
}