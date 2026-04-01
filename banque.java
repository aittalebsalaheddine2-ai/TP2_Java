package CompteBancaire;

public class banque {

    private String nom;
    private comptebancaire[] comptes;
    private int nbActuels;

 // Constructeur
    public banque(String nom, int capacite) {
        this.nom = nom;
        comptes = new comptebancaire[capacite];
        nbActuels = 0;
    }

 // Ajouter compte
    public void ajouterCompte(comptebancaire c) {
        if (nbActuels < comptes.length) {
            comptes[nbActuels] = c;
            nbActuels++;
        } else {
            System.out.println("Banque pleine !");
        }
    }

    // Afficher tous
    public void afficherTous() {
        for (int i = 0; i < nbActuels; i++) {
            comptes[i].afficher();
        }
    }
}
