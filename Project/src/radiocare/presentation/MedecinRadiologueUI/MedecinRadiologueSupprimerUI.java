package radiocare.presentation.MedecinRadiologueUI;

import java.util.Scanner;
import radiocare.controllers.MedecinRadiologueController;

public class MedecinRadiologueSupprimerUI {
    private final MedecinRadiologueController controller;
    private final Scanner scanner=new Scanner(System.in);
    public MedecinRadiologueSupprimerUI(MedecinRadiologueController controller) {
        this.controller=controller;
    }
    public void afficher() {
        System.out.print("id médecin : ");
        controller.supprimerMedecin(Integer.parseInt(scanner.nextLine()));
        System.out.println("supprimé");
    }
}