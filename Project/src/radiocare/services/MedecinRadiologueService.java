package radiocare.services;

import java.time.YearMonth;
import java.util.ArrayList;
import radiocare.Exception.CinNumberException;
import radiocare.Exception.ShortName;
import radiocare.entities.MedecinRadiologue;
import radiocare.repositories.MedecinRadiologueDAO;

public class MedecinRadiologueService {
    private final MedecinRadiologueDAO medecinDAO;
    public MedecinRadiologueService(MedecinRadiologueDAO medecinDAO) {
        this.medecinDAO=medecinDAO;
    }
    public void ajouterMedecin(MedecinRadiologue m) throws CinNumberException, ShortName {
        if(m==null) {
            throw new IllegalArgumentException("médecin invalide");
        }
        validerInfos(m.getCin(), m.getNom(), m.getPrenom());
        if(m.getTarifPourcentageActe()<0 || m.getTarifPourcentageActe()>100) {
            throw new IllegalArgumentException("pourcentage invalide (0..100)");
        }
        if(medecinDAO.rechercherMedecin(m.getIdMedecin())!=null) {
            throw new IllegalArgumentException("id médecin déjà existant");
        }
        medecinDAO.create(m);
    }
    public void modifierMedecin(MedecinRadiologue m) throws CinNumberException, ShortName {
        if(m==null || medecinDAO.rechercherMedecin(m.getIdMedecin())==null) {
            throw new IllegalArgumentException("médecin introuvable");
        }
        validerInfos(m.getCin(), m.getNom(), m.getPrenom());
        if(m.getTarifPourcentageActe()<0 || m.getTarifPourcentageActe()>100) {
            throw new IllegalArgumentException("pourcentage invalide (0..100)");
        }
        medecinDAO.update(m);
    }
    public void supprimerMedecin(int idMedecin) {
        if(medecinDAO.rechercherMedecin(idMedecin)==null) {
            throw new IllegalArgumentException("médecin introuvable");
        }
        medecinDAO.delete(idMedecin);
    }
    public MedecinRadiologue rechercherMedecin(int idMedecin) {
        return medecinDAO.rechercherMedecin(idMedecin);
    }
    public ArrayList<MedecinRadiologue> listerMedecins() {
        return medecinDAO.read();
    }
    public void changerDisponibilite(int idMedecin, boolean disponible) {
        medecinDAO.changerDisponibilite(idMedecin, disponible);
    }
    public double calculerHonorairesMensuels(int idMedecin, YearMonth mois, double sommeTarifHtActesRealises) {
        MedecinRadiologue m=medecinDAO.rechercherMedecin(idMedecin);
        if(m==null) {
            throw new IllegalArgumentException("médecin introuvable");
        }
        if(mois==null || sommeTarifHtActesRealises<0) {
            throw new IllegalArgumentException("mois ou somme invalides");
        }
        return sommeTarifHtActesRealises*(m.getTarifPourcentageActe()/100.0);
    }
    private void validerInfos(int cin, String nom, String prenom) throws CinNumberException, ShortName {
        if(cin<10000000 || cin>99999999) {
            throw new CinNumberException("cin invalide (8 chiffres requis)");
        }
        if(nom==null || nom.trim().length()<3 || prenom==null || prenom.trim().length()<3) {
            throw new ShortName("nom ou prénom trop court");
        }
    }
}