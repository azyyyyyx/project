package radiocare.controllers;

import java.time.YearMonth;
import java.util.ArrayList;
import radiocare.Exception.CinNumberException;
import radiocare.Exception.ShortName;
import radiocare.entities.MedecinRadiologue;
import radiocare.services.MedecinRadiologueService;

public class MedecinRadiologueController {
    private final MedecinRadiologueService service;
    public MedecinRadiologueController(MedecinRadiologueService service) {
        this.service=service;
    }
    public void ajouterMedecin(MedecinRadiologue m) throws CinNumberException, ShortName {
        service.ajouterMedecin(m);
    }
    public void modifierMedecin(MedecinRadiologue m) throws CinNumberException, ShortName {
        service.modifierMedecin(m);
    }
    public void supprimerMedecin(int idMedecin) {
        service.supprimerMedecin(idMedecin);
    }
    public MedecinRadiologue rechercherMedecin(int idMedecin) {
        return service.rechercherMedecin(idMedecin);
    }
    public ArrayList<MedecinRadiologue> listerMedecins() {
        return service.listerMedecins();
    }
    public void changerDisponibilite(int idMedecin, boolean disponible) {
        service.changerDisponibilite(idMedecin, disponible);
    }
    public double calculerHonorairesMensuels(int idMedecin, YearMonth mois, double sommeTarifHtActesRealises) {
        return service.calculerHonorairesMensuels(idMedecin, mois, sommeTarifHtActesRealises);
    }
}