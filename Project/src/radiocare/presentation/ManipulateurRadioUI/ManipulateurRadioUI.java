package radiocare.presentation.ManipulateurRadioUI;

import java.time.YearMonth;
import java.util.Scanner;
import radiocare.controllers.ManipulateurRadioController;
import radiocare.entities.ManipulateurRadio;

public class ManipulateurRadioUI {
    private final ManipulateurRadioController controller;
    private final Scanner scanner=new Scanner(System.in);
    public ManipulateurRadioUI(ManipulateurRadioController controller) {
        this.controller=controller;
    }
    public void afficherMenu() {
        int choix;
        do {
            System.out.println("\nmanipulateur radio");
            System.out.println("1. ajouter");
            System.out.println("2. rechercher");
            System.out.println("3. lister");
            System.out.println("4. supprimer");
            System.out.println("5. calculer salaire mensuel");
            System.out.println("0. retour");
            System.out.print("choix : ");
            choix=Integer.parseInt(scanner.nextLine());
            try {
                switch(choix) {
                    case 1 -> ManipulateurRadioCreateUI.add(controller);
                    case 2 -> new ManipulateurRadioRechercherUI(controller).afficher();
                    case 3 -> lister();
                    case 4 -> new ManipulateurRadioSupprimerUI(controller).afficher();
                    case 5 -> calculerSalaire();
                    case 0 -> System.out.println("retour...");
                    default -> System.out.println("choix invalide");
                }
            } catch(IllegalArgumentException e) {
                System.out.println("erreur : "+e.getMessage());
            }
        } while(choix!=0);
    }
    private void lister() {
        for(ManipulateurRadio m : controller.listerManipulateurs()) {
            System.out.println(m.getIdManip()+" | "+m.getNom()+" "+m.getPrenom()+" | "+m.getTarifHoraire()+"/h | dispo="+m.isStatutDispo());
        }
    }
    private void calculerSalaire() {
        System.out.print("id manipulateur : ");
        int id=Integer.parseInt(scanner.nextLine());
        System.out.print("mois (yyyy-mm) : ");
        YearMonth mois=YearMonth.parse(scanner.nextLine().trim());
        System.out.print("heures actes réalisés : ");
        double hActes=Double.parseDouble(scanner.nextLine());
        System.out.print("heures garde : ");
        double hGarde=Double.parseDouble(scanner.nextLine());
        System.out.println("salaire : "+controller.calculerSalaireMensuel(id, mois, hActes, hGarde));
    }
}