package fr.eni.demospringcore.bo;


public class Violoniste {

    private Violon violon;

    /**
     * IoC : on définit un constructeur chargé de l'Injection de Dépendance
     * @param violon
     */
    public Violoniste(Violon violon) {
        this.violon = violon;
    }

    public void jouer() {
        violon.jouer();
    }

}
