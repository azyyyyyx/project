package radiocare.presentation.MedecinRadiologueUI;

import java.time.YearMonth;
import java.util.Scanner;
import radiocare.controllers.MedecinRadiologueController;
import radiocare.entities.MedecinRadiologue;

public class MedecinRadiologueUI {
    private final MedecinRadiologueController controller;
    private final Scanner scanner=new Scanner(System.in);
    public MedecinRadiologueUI(MedecinRadiologueController controller) {
        this.controller=controller;
    }
    public void afficherMenu() {
        int choix;
        do {
            System.out.println("\nmedecin radiologue");
            System.out.println("1. ajouter");
            System.out.println("2. rechercher");
            System.out.println("3. lister");
            System.out.println("4. supprimer");
            System.out.println("5. calculer honoraires mensuels");
            System.out.println("0. retour");
            System.out.print("choix : ");
            choix=Integer.parseInt(scanner.nextLine());
            try {
                switch(choix) {
                    case 1 -> MedecinRadiologueCreateUI.add(controller);
                    case 2 -> new MedecinRadiologueRechercherUI(controller).afficher();
                    case 3 -> lister();
                    case 4 -> new MedecinRadiologueSupprimerUI(controller).afficher();
                    case 5 -> calculerHonoraires();
                    case 0 -> System.out.println("retour...");
                    default -> System.out.println("choix invalide");
                }
            } catch(IllegalArgumentException e) {
                System.out.println("erreur : "+e.getMessage());
            }
        } while(choix!=0);
    }
    private void lister() {
        for(MedecinRadiologue m : controller.listerMedecins()) {
            System.out.println(m.getIdMedecin()+" | "+m.getNom()+" "+m.getPrenom()+" | "+m.getSpecialite()+" | "+m.getTarifPourcentageActe()+"%");
        }
    }
    private void calculerHonoraires() {
        System.out.print("id médecin : ");
        int id=Integer.parseInt(scanner.nextLine());
        System.out.print("mois (yyyy-mm) : ");
        YearMonth mois=YearMonth.parse(scanner.nextLine().trim());
        System.out.print("somme tarif ht actes réalisés : ");
        double somme=Double.parseDouble(scanner.nextLine());
        System.out.println("honoraires : "+controller.calculerHonorairesMensuels(id, mois, somme));
    }
}