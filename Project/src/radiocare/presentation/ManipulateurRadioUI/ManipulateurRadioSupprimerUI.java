package radiocare.presentation.ManipulateurRadioUI;

import java.util.Scanner;
import radiocare.controllers.ManipulateurRadioController;

public class ManipulateurRadioSupprimerUI {
    private final ManipulateurRadioController controller;
    private final Scanner scanner=new Scanner(System.in);
    public ManipulateurRadioSupprimerUI(ManipulateurRadioController controller) {
        this.controller=controller;
    }
    public void afficher() {
        System.out.print("id manipulateur : ");
        controller.supprimerManipulateur(Integer.parseInt(scanner.nextLine()));
        System.out.println("supprimé");
    }
}	