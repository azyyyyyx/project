package radiocare.presentation;

import radiocare.controllers.RendezVousController;
import radiocare.entities.RendezVous;

import java.util.Scanner;

public class RendezVousUI {
    private final RendezVousController controller = new RendezVousController();
    private final Scanner scanner = new Scanner(System.in);

    public void afficherMenu() {
        int choix;
        do {
            System.out.println("\n=== PLANIFICATION DES RDV & CONFLITS (F4) ===");
            System.out.println("1. Planifier un rendez-vous");
            System.out.println("2. Afficher le planning hebdomadaire");
            System.out.println("3. Supprimer un rendez-vous");
            System.out.println("0. Retour");
            System.out.print("Choix : ");
            choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1 -> planifier();
                case 2 -> System.out.println(controller.getPlanningHebdomadaire());
                case 3 -> supprimer();
                case 0 -> System.out.println("Retour au menu principal.");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }

    private void planifier() {
        System.out.print("Date (ex: 2026-12-25) : ");
        String date = scanner.nextLine();
        System.out.print("Heure début (format HH:mm, ex: 09:30) : ");
        String heureDebut = scanner.nextLine();
        System.out.print("Durée (minutes) : ");
        int duree = Integer.parseInt(scanner.nextLine());
        System.out.print("ID Patient : ");
        int idPatient = Integer.parseInt(scanner.nextLine());
        System.out.print("ID Médecin : ");
        int idMedecin = Integer.parseInt(scanner.nextLine());
        System.out.print("ID Manipulateur : ");
        int idManip = Integer.parseInt(scanner.nextLine());
        System.out.print("ID Salle : ");
        int idSalle = Integer.parseInt(scanner.nextLine());
        System.out.print("ID Examen : ");
        int idExamen = Integer.parseInt(scanner.nextLine());

        System.out.print("Solde débiteur du patient (DT) : ");
        double soldeDebiteur = Double.parseDouble(scanner.nextLine());
        System.out.print("Contre-indication médicale ? (true/false) : ");
        boolean contreIndication = Boolean.parseBoolean(scanner.nextLine());
        System.out.print("Manipulateur habilité pour cet équipement ? (true/false) : ");
        boolean manipHabilite = Boolean.parseBoolean(scanner.nextLine());

        RendezVous rdv = new RendezVous(date, heureDebut, duree, idPatient, idMedecin, idManip, idSalle, idExamen, RendezVous.StatutRDV.planifie);
        System.out.println(controller.planifierRendezVous(rdv, soldeDebiteur, contreIndication, manipHabilite));
    }

    private void supprimer() {
        System.out.print("ID du RDV à supprimer : ");
        int id = Integer.parseInt(scanner.nextLine());
        if (controller.supprimerRendezVous(id)) {
            System.out.println("Rendez-vous supprimé.");
        } else {
            System.out.println("Rendez-vous introuvable.");
        }
    }
}