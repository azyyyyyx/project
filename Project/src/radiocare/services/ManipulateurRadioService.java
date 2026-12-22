package radiocare.services;

import java.time.YearMonth;
import java.util.ArrayList;
import radiocare.Exception.CinNumberException;
import radiocare.Exception.ShortName;
import radiocare.entities.ManipulateurRadio;
import radiocare.entities.ManipulateurRadio.Habilitation;
import radiocare.repositories.ManipulateurRadioDAO;

public class ManipulateurRadioService {
    private final ManipulateurRadioDAO manipulateurDAO;
    public ManipulateurRadioService(ManipulateurRadioDAO manipulateurDAO) {
        this.manipulateurDAO=manipulateurDAO;
    }
    public void ajouterManipulateur(ManipulateurRadio m) throws CinNumberException, ShortName {
        if(m==null) {
            throw new IllegalArgumentException("manipulateur invalide");
        }
        validerInfos(m.getCin(), m.getNom(), m.getPrenom());
        if(m.getTarifHoraire()<0) {
            throw new IllegalArgumentException("tarif horaire négatif");
        }
        if(manipulateurDAO.rechercherManipulateur(m.getIdManip())!=null) {
            throw new IllegalArgumentException("id manipulateur déjà existant");
        }
        manipulateurDAO.create(m);
    }
    public void modifierManipulateur(ManipulateurRadio m) throws CinNumberException, ShortName {
        if(m==null || manipulateurDAO.rechercherManipulateur(m.getIdManip())==null) {
            throw new IllegalArgumentException("manipulateur introuvable");
        }
        validerInfos(m.getCin(), m.getNom(), m.getPrenom());
        if(m.getTarifHoraire()<0) {
            throw new IllegalArgumentException("tarif horaire négatif");
        }
        manipulateurDAO.update(m);
    }
    public void supprimerManipulateur(int idManip) {
        if(manipulateurDAO.rechercherManipulateur(idManip)==null) {
            throw new IllegalArgumentException("manipulateur introuvable");
        }
        manipulateurDAO.delete(idManip);
    }
    public ManipulateurRadio rechercherManipulateur(int idManip) {
        return manipulateurDAO.rechercherManipulateur(idManip);
    }
    public ArrayList<ManipulateurRadio> listerManipulateurs() {
        return manipulateurDAO.read();
    }
    public void changerStatutDispo(int idManip, boolean disponible) {
        manipulateurDAO.changerStatutDispo(idManip, disponible);
    }
    public boolean verifierHabilitation(int idManip, Habilitation cible) {
        return manipulateurDAO.aHabilitation(idManip, cible);
    }
    public double calculerSalaireMensuel(int idManip, YearMonth mois, double heuresActesRealises, double heuresGarde) {
        ManipulateurRadio m=manipulateurDAO.rechercherManipulateur(idManip);
        if(m==null) {
            throw new IllegalArgumentException("manipulateur introuvable");
        }
        if(mois==null || heuresActesRealises<0 || heuresGarde<0) {
            throw new IllegalArgumentException("heures ou mois invalides");
        }
        return (heuresActesRealises+heuresGarde)*m.getTarifHoraire();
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