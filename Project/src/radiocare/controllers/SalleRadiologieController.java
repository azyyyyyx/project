package radiocare.controllers;

import radiocare.entities.SalleRadiologie;
import radiocare.services.SalleRadiologieService;

import java.util.List;

public class SalleRadiologieController {
    private final SalleRadiologieService service = new SalleRadiologieService();

    public void ajouterSalle(String nom, int etage, String typeSalle, int equipementID, double normeBlindage, boolean statutDispo) {
        service.ajouterSalle(nom, etage, typeSalle, equipementID, normeBlindage, statutDispo);
    }

    public List<SalleRadiologie> getToutesLesSalles() {
        return service.listerSalles();
    }

    public boolean supprimerSalle(int id) {
        return service.supprimerSalle(id);
    }
}
