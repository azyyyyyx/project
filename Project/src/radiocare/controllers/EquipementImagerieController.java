package radiocare.controllers;

import radiocare.entities.EquipementImagerie;
import radiocare.entities.EquipementImagerie.StatutEquipement;
import radiocare.entities.EquipementImagerie.TypeEquipement;
import radiocare.services.EquipementImagerieService;

import java.util.List;

public class EquipementImagerieController {
    private final EquipementImagerieService service = new EquipementImagerieService();

    public void ajouterEquipement(TypeEquipement type, String marque, double heuresCumulees, double heuresAvantMaint, StatutEquipement statut) {
        service.ajouterEquipement(type, marque, heuresCumulees, heuresAvantMaint, statut);
    }

    public List<EquipementImagerie> getTousLesEquipements() {
        return service.listerEquipements();
    }

    public String enregistrerUtilisation(int id, double heures) {
        return service.enregistrerUtilisation(id, heures);
    }

    public boolean ajouterJustificatif(int id, String justificatif) {
        return service.ajouterJustificatifMaintenance(id, justificatif);
    }

    public List<String> getJustificatifs(int id) {
        return service.getJustificatifs(id);
    }

    public boolean effectuerMaintenance(int id, double nouveauQuota) {
        return service.effectuerMaintenance(id, nouveauQuota);
    }

    public List<String> getAlertes() {
        return service.getAlertesMaintenance();
    }

    public boolean supprimerEquipement(int id) {
        return service.supprimerEquipement(id);
    }
}