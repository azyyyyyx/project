package radiocare.services;

import radiocare.entities.EquipementImagerie;
import radiocare.entities.EquipementImagerie.StatutEquipement;
import radiocare.entities.EquipementImagerie.TypeEquipement;
import radiocare.repositories.EquipementImagerieDAO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EquipementImagerieService {
    private static final double SEUIL_ALERTE_HEURES = 10.0; // Alerte si <= 10h restantes
    private final EquipementImagerieDAO dao = new EquipementImagerieDAO();
    
    // Stockage des justificatifs par idEquipement (puisque l'entité n'a pas cet attribut)
    private final Map<Integer, List<String>> justificatifsParEquipement = new HashMap<>();

    public void ajouterEquipement(TypeEquipement type, String marque, double heuresCumulees, double heuresAvantMaintenance, StatutEquipement statut) {
        EquipementImagerie eq = new EquipementImagerie(type, marque, heuresCumulees, heuresAvantMaintenance, statut);
        dao.add(eq);
    }

    public List<EquipementImagerie> listerEquipements() {
        return dao.read();
    }

    public boolean supprimerEquipement(int id) {
        justificatifsParEquipement.remove(id);
        return dao.delete(id);
    }

    // Décompte des heures après utilisation et vérification d'alerte
    public String enregistrerUtilisation(int idEquipement, double heuresUtilisees) {
        EquipementImagerie eq = dao.rechercherEquipement(idEquipement);
        if (eq == null) {
            return "Erreur : Équipement introuvable.";
        }
        if (heuresUtilisees <= 0) {
            return "Erreur : Le nombre d'heures doit être positif.";
        }

        eq.setHeuresCumulees(eq.getHeuresCumulees() + heuresUtilisees);
        eq.setHeuresRestantesMaintenance(Math.max(0, eq.getHeuresRestantesMaintenance() - heuresUtilisees));

        String message = "Utilisation enregistrée (" + heuresUtilisees + "h).";
        if (eq.getHeuresRestantesMaintenance() == 0) {
            eq.setStatut(StatutEquipement.en_maintenance);
            message += "\nALERTE CRITIQUE SECRÉTARIAT : Échéance atteinte ! Appareil passé 'en_maintenance'.";
        } else if (eq.getHeuresRestantesMaintenance() <= SEUIL_ALERTE_HEURES) {
            message += "\nALERTE SECRÉTARIAT : Maintenance préventive proche (" + eq.getHeuresRestantesMaintenance() + "h restantes).";
        }

        dao.update(eq);
        return message;
    }

    // Saisie textuelle des pièces justificatives et factures de pièces de rechange
    public boolean ajouterJustificatifMaintenance(int idEquipement, String referenceFactureOuPiece) {
        EquipementImagerie eq = dao.rechercherEquipement(idEquipement);
        if (eq == null || referenceFactureOuPiece == null || referenceFactureOuPiece.trim().isEmpty()) {
            return false;
        }
        justificatifsParEquipement
            .computeIfAbsent(idEquipement, k -> new ArrayList<>())
            .add(referenceFactureOuPiece);
        return true;
    }

    public List<String> getJustificatifs(int idEquipement) {
        return justificatifsParEquipement.getOrDefault(idEquipement, new ArrayList<>());
    }

    // Réinitialiser après maintenance effectuée
    public boolean effectuerMaintenance(int idEquipement, double nouveauQuotaHeures) {
        EquipementImagerie eq = dao.rechercherEquipement(idEquipement);
        if (eq == null) return false;
        eq.setHeuresRestantesMaintenance(nouveauQuotaHeures);
        eq.setStatut(StatutEquipement.en_service);
        dao.update(eq);
        return true;
    }

    // Récupérer la liste des alertes pour le secrétariat
    public List<String> getAlertesMaintenance() {
        List<String> alertes = new ArrayList<>();
        for (EquipementImagerie eq : dao.read()) {
            if (eq.getHeuresRestantesMaintenance() <= SEUIL_ALERTE_HEURES) {
                alertes.add("ALERTE : " + eq.getType() + " (ID " + eq.getIdEquipement() + ") - " +
                            eq.getHeuresRestantesMaintenance() + "h restantes avant maintenance.");
            }
        }
        return alertes;
    }
}