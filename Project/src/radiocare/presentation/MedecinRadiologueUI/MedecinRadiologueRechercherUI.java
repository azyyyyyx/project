package radiocare.presentation.MedecinRadiologueUI;

import java.util.Scanner;
import radiocare.controllers.MedecinRadiologueController;
import radiocare.entities.MedecinRadiologue;

public class MedecinRadiologueRechercherUI {
    private final MedecinRadiologueController controller;
    private final Scanner scanner=new Scanner(System.in);
    public MedecinRadiologueRechercherUI(MedecinRadiologueController controller) {
        this.controller=controller;
    }
    public void afficher() {
        System.out.print("id médecin : ");
        int id=Integer.parseInt(scanner.nextLine());
        MedecinRadiologue m=controller.rechercherMedecin(id);
        if(m==null) {
            System.out.println("médecin introuvable");
        } else {
            System.out.println(m.getIdMedecin()+" | "+m.getNom()+" "+m.getPrenom()+" | "+m.getSpecialite()+" | "+m.getTarifPourcentageActe()+"%");
        }
    }
}