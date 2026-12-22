package radiocare.presentation.ManipulateurRadioUI;

import java.util.Scanner;
import radiocare.controllers.ManipulateurRadioController;
import radiocare.entities.ManipulateurRadio;

public class ManipulateurRadioRechercherUI {
    private final ManipulateurRadioController controller;
    private final Scanner scanner=new Scanner(System.in);
    public ManipulateurRadioRechercherUI(ManipulateurRadioController controller) {
        this.controller=controller;
    }
    public void afficher() {
        System.out.print("id manipulateur : ");
        int id=Integer.parseInt(scanner.nextLine());
        ManipulateurRadio m=controller.rechercherManipulateur(id);
        if(m==null) {
            System.out.println("manipulateur introuvable");
        } else {
            System.out.println(m.getIdManip()+" | "+m.getNom()+" "+m.getPrenom()+" | "+m.getTarifHoraire()+"/h | dispo="+m.isStatutDispo());
        }
    }
}