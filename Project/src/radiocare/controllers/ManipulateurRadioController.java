package radiocare.controllers;

import java.time.YearMonth;
import java.util.ArrayList;
import radiocare.Exception.CinNumberException;
import radiocare.Exception.ShortName;
import radiocare.entities.ManipulateurRadio;
import radiocare.entities.ManipulateurRadio.Habilitation;
import radiocare.services.ManipulateurRadioService;

public class ManipulateurRadioController {
    private final ManipulateurRadioService service;
    public ManipulateurRadioController(ManipulateurRadioService service) {
        this.service=service;
    }
    public void ajouterManipulateur(ManipulateurRadio m) throws CinNumberException, ShortName {
        service.ajouterManipulateur(m);
    }
    public void modifierManipulateur(ManipulateurRadio m) throws CinNumberException, ShortName {
        service.modifierManipulateur(m);
    }
    public void supprimerManipulateur(int idManip) {
        service.supprimerManipulateur(idManip);
    }
    public ManipulateurRadio rechercherManipulateur(int idManip) {
        return service.rechercherManipulateur(idManip);
    }
    public ArrayList<ManipulateurRadio> listerManipulateurs() {
        return service.listerManipulateurs();
    }
    public void changerStatutDispo(int idManip, boolean disponible) {
        service.changerStatutDispo(idManip, disponible);
    }
    public boolean verifierHabilitation(int idManip, Habilitation cible) {
        return service.verifierHabilitation(idManip, cible);
    }
    public double calculerSalaireMensuel(int idManip, YearMonth mois, double heuresActesRealises, double heuresGarde) {
        return service.calculerSalaireMensuel(idManip, mois, heuresActesRealises, heuresGarde);
    }
}