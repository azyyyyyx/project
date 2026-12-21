package radiocare.repositories;

import java.util.ArrayList;
import radiocare.entities.EquipementImagerie;

public class EquipementImagerieDAO {
    private ArrayList<EquipementImagerie> equipements = new ArrayList<>();

    public void add(EquipementImagerie e) {
        equipements.add(e);
    }

    public EquipementImagerie rechercherEquipement(int id) {
        for (EquipementImagerie e : equipements) {
            if (e.getIdEquipement() == id) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<EquipementImagerie> read() {
        return new ArrayList<>(equipements);
    }

    public void update(EquipementImagerie e) {
        for (int i = 0; i < equipements.size(); i++) {
            if (equipements.get(i).getIdEquipement() == e.getIdEquipement()) {
                equipements.set(i, e);
            }
        }
    }

    public boolean delete(int id) {
        for (int i = 0; i < equipements.size(); i++) {
            if (equipements.get(i).getIdEquipement() == id) {
                equipements.remove(i);
                return true;
            }
        }
        return false;
    }
}
