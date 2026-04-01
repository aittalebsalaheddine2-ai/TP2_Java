package CompteBancaire;

public class testbanque {

    public static void main(String[] args) {

        // 1. Création banque
        banque b = new banque("MarocBank", 1500);

        // 2. Création comptes
        comptebancaire c1 = new comptebancaire("Salah", 1000, 500);
        comptebancaire c2 = new comptebancaire("Ali", 2000, 300);
        comptebancaire c3 = new comptebancaire("Sara", 500, 200);

        // 3. Ajouter comptes
        b.ajouterCompte(c1);
        b.ajouterCompte(c2);
        b.ajouterCompte(c3);

        // 4. Opérations
        c1.deposer(300);
        c1.retirer(1200);

        c2.virementVers(c3, 500);

        // 5. Affichage
        b.afficherTous();

        // 6. Intérêts
        System.out.println("Solde avec intérêt c2: " + c2.calculerSoldeAvecInterets());
        System.out.println("Solde avec bonus c2: " + c2.calculerSoldeAvecInterets(0.015));

        // 7. Infos globales
        System.out.println("Nombre de comptes: " + comptebancaire.getNbComptes());
        System.out.println("Taux d'intérêt: " + comptebancaire.getTauxInteretAnnuel());
    }
}
