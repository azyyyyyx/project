package radiocare.services;

import radiocare.entities.SalleRadiologie;
import radiocare.repositories.SalleRadiologieDAO;

import java.util.List;

public class SalleRadiologieService {
    private final SalleRadiologieDAO dao = new SalleRadiologieDAO();

    public void ajouterSalle(String nom, int etage, String typeSalle, int equipementID, double normeBlindage, boolean statutDispo) {
        SalleRadiologie salle = new SalleRadiologie(nom, etage, typeSalle, equipementID, normeBlindage, statutDispo);
        dao.add(salle);
    }

    public List<SalleRadiologie> listerSalles() {
        return dao.read();
    }

    public boolean supprimerSalle(int id) {
        return dao.delete(id);
    }
}