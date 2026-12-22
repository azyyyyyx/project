package radiocare.services;

import radiocare.entities.EquipementImagerie;
import radiocare.entities.RendezVous;
import radiocare.entities.SalleRadiologie;

import java.time.LocalTime;
import java.util.List;

public class MoteurConflitsService {

    private static final double SEUIL_DETTE_PATIENT = 500.0;

    private boolean creneauxChevauchent(RendezVous r1, RendezVous r2) {
        if (!r1.getDate().equals(r2.getDate())) {
            return false;
        }
        LocalTime debut1 = LocalTime.parse(r1.getHeureDebut());
        LocalTime fin1 = debut1.plusMinutes(r1.getDureeMinutes());

        LocalTime debut2 = LocalTime.parse(r2.getHeureDebut());
        LocalTime fin2 = debut2.plusMinutes(r2.getDureeMinutes());

        return debut1.isBefore(fin2) && debut2.isBefore(fin1);
    }

    public String verifierConflits(
            RendezVous nouveauRdv,
            List<RendezVous> rdvExistants,
            EquipementImagerie equipement,
            SalleRadiologie salle,
            double soldeDebiteurPatient,
            boolean contreIndicationMedicale,
            boolean manipHabilite) {

        // Conflit 1 & Conflit 2 : Double réservation Salle/Équipement et chevauchement Médecin/Manipulateur
        for (RendezVous existant : rdvExistants) {
            if (existant.getIdRDV() == nouveauRdv.getIdRDV()) continue;
            if ("Annulé".equalsIgnoreCase(String.valueOf(existant.getStatut()))) continue;

            if (creneauxChevauchent(nouveauRdv, existant)) {
                if (existant.getIdSalle() == nouveauRdv.getIdSalle()) {
                    return "CONFLIT 1 : La salle (ID " + nouveauRdv.getIdSalle() + ") est déjà réservée sur ce créneau.";
                }
                if (existant.getIdMedecin() == nouveauRdv.getIdMedecin()) {
                    return "CONFLIT 2 : Le médecin (ID " + nouveauRdv.getIdMedecin() + ") a déjà un examen sur ce créneau.";
                }
                if (existant.getIdManip() == nouveauRdv.getIdManip()) {
                    return "CONFLIT 2 : Le manipulateur (ID " + nouveauRdv.getIdManip() + ") a déjà un examen sur ce créneau.";
                }
            }
        }

        // Conflit 3 : Dépassement du potentiel d'heures matériel avant maintenance
        if (equipement != null) {
            double dureeEnHeures = nouveauRdv.getDureeMinutes() / 60.0;
            if (equipement.getStatut() != EquipementImagerie.StatutEquipement.en_service) {
                return "CONFLIT 3 : L'équipement (ID " + equipement.getIdEquipement() + ") n'est pas en service (" + equipement.getStatut() + ").";
            }
            if (dureeEnHeures > equipement.getHeuresRestantesMaintenance()) {
                return "CONFLIT 3 : La durée de l'examen (" + dureeEnHeures + "h) dépasse le quota restant avant maintenance (" + equipement.getHeuresRestantesMaintenance() + "h).";
            }
        }

        // Conflit 4 : Incompatibilité d'habilitation du manipulateur
        if (!manipHabilite) {
            return "CONFLIT 4 : Le manipulateur (ID " + nouveauRdv.getIdManip() + ") ne possède pas l'habilitation requise pour cet équipement.";
        }

        // Conflit 5 : Blocage médical ou financier du patient
        if (contreIndicationMedicale) {
            return "CONFLIT 5 : Contre-indication médicale majeure détectée dans le dossier patient.";
        }
        if (soldeDebiteurPatient > SEUIL_DETTE_PATIENT) {
            return "CONFLIT 5 : Solde débiteur patient trop élevé (" + soldeDebiteurPatient + " DT > " + SEUIL_DETTE_PATIENT + " DT).";
        }

        return null;
    }
}