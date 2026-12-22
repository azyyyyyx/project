package radiocare.repositories;

import java.util.ArrayList;
import radiocare.entities.RendezVous;

public class RendezVousDAO {
    private ArrayList<RendezVous> rendezVousList = new ArrayList<>();

    public void add(RendezVous rdv) {
        rendezVousList.add(rdv);
    }

    public RendezVous rechercherRendezVous(int id) {
        for (RendezVous rdv : rendezVousList) {
            if (rdv.getIdRDV() == id) {
                return rdv;
            }
        }
        return null;
    }

    public ArrayList<RendezVous> read() {
        return new ArrayList<>(rendezVousList);
    }

    public void update(RendezVous rdvModifie) {
        for (int i = 0; i < rendezVousList.size(); i++) {
            if (rendezVousList.get(i).getIdRDV() == rdvModifie.getIdRDV()) {
                rendezVousList.set(i, rdvModifie);
                return;
            }
        }
    }

    public boolean delete(int id) {
        for (int i = 0; i < rendezVousList.size(); i++) {
            if (rendezVousList.get(i).getIdRDV() == id) {
                rendezVousList.remove(i);
                return true;
            }
        }
        return false;
    }
}