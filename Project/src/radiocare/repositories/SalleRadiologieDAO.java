package radiocare.repositories;

import java.util.ArrayList;
import radiocare.entities.SalleRadiologie;

public class SalleRadiologieDAO {
    private ArrayList<SalleRadiologie> salles = new ArrayList<>();

    public void add(SalleRadiologie s) {
        salles.add(s);
    }

    public SalleRadiologie rechercherSalle(int id) {
        for (SalleRadiologie s : salles) {
            if (s.getIdSalle() == id) {
                return s;
            }
        }
        return null;
    }

    public ArrayList<SalleRadiologie> read() {
        return new ArrayList<>(salles);
    }

    public void update(SalleRadiologie s) {
        for (int i = 0; i < salles.size(); i++) {
            if (salles.get(i).getIdSalle() == s.getIdSalle()) {
                salles.set(i, s);
            }
        }
    }

    public boolean delete(int id) {
        for (int i = 0; i < salles.size(); i++) {
            if (salles.get(i).getIdSalle() == id) {
                salles.remove(i);
                return true;
            }
        }
        return false;
    }
}