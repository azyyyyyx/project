package radiocare.presentation;

import radiocare.controllers.SalleRadiologieController;
import radiocare.entities.SalleRadiologie;

import java.util.List;
import java.util.Scanner;

public class SalleRadiologieUI {
    private final SalleRadiologieController controller = new SalleRadiologieController();
    private final Scanner scanner = new Scanner(System.in);

    public void afficherMenu() {
        int choix;
        do {
            System.out.println("\n=== GESTION DES SALLES DE RADIOLOGIE (F2) ===");
            System.out.println("1. Ajouter une salle");
            System.out.println("2. Lister toutes les salles");
            System.out.println("3. Supprimer une salle");
            System.out.println("0. Retour");
            System.out.print("Choix : ");
            choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1 -> ajouter();
                case 2 -> lister();
                case 3 -> supprimer();
                case 0 -> System.out.println("Retour au menu principal.");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }

    private void ajouter() {
        System.out.print("Nom de la salle : ");
        String nom = scanner.nextLine();
        System.out.print("Numéro d'étage : ");
        int etage = Integer.parseInt(scanner.nextLine());
        System.out.print("Type de salle : ");
        String type = scanner.nextLine();
        System.out.print("ID de l'équipement attribué : ");
        int eqId = Integer.parseInt(scanner.nextLine());
        System.out.print("Norme blindage plomb (nombre, ex: 2.5) : ");
        double blindage = Double.parseDouble(scanner.nextLine());
        System.out.print("Disponible ? (true / false) : ");
        boolean statutDispo = Boolean.parseBoolean(scanner.nextLine());

        controller.ajouterSalle(nom, etage, type, eqId, blindage, statutDispo);
        System.out.println("Salle ajoutée avec succès !");
    }

    private void lister() {
        List<SalleRadiologie> salles = controller.getToutesLesSalles();
        if (salles.isEmpty()) {
            System.out.println("Aucune salle enregistrée.");
        } else {
            salles.forEach(System.out::println);
        }
    }

    private void supprimer() {
        System.out.print("ID de la salle à supprimer : ");
        int id = Integer.parseInt(scanner.nextLine());
        if (controller.supprimerSalle(id)) {
            System.out.println("Salle supprimée.");
        } else {
            System.out.println("Salle introuvable.");
        }
    }
}
