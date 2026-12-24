package radiocare.repositories;

import java.util.ArrayList;
import radiocare.entities.ManipulateurRadio;
import radiocare.entities.ManipulateurRadio.Habilitation;

public class ManipulateurRadioDAO {

	private ArrayList<ManipulateurRadio> manipulateurs = new ArrayList<>();

	public void create(ManipulateurRadio m) {
		manipulateurs.add(m);
	}

	public ManipulateurRadio rechercherManipulateur(int idManip) {
		for (ManipulateurRadio m : manipulateurs) {
			if (m.getIdManip() == idManip) {
				return m;
			}
		}
		return null;
	}

	public ManipulateurRadio rechercherParCin(int cin) {
		for (ManipulateurRadio m : manipulateurs) {
			if (m.getCin() == cin) {
				return m;
			}
		}
		return null;
	}

	public ArrayList<ManipulateurRadio> read() {
		return new ArrayList<>(manipulateurs);
	}

	public void update(ManipulateurRadio m) {
		for (int i = 0; i < manipulateurs.size(); i++) {
			if (manipulateurs.get(i).getIdManip() == m.getIdManip()) {
				manipulateurs.set(i, m);
				return;
			}
		}
	}

	public void delete(int idManip) {
		for (int i = 0; i < manipulateurs.size(); i++) {
			if (manipulateurs.get(i).getIdManip() == idManip) {
				manipulateurs.remove(i);
				return;
			}
		}
	}

	public void changerStatutDispo(int idManip, boolean disponible) {
		ManipulateurRadio m = rechercherManipulateur(idManip);
		if (m == null) {
			throw new IllegalArgumentException("Manipulateur n'existe pas");
		}
		m.setStatutDispo(disponible);
	}

	public boolean aHabilitation(int idManip, Habilitation cible) {
		ManipulateurRadio m = rechercherManipulateur(idManip);
		if (m == null || m.getHabilitations() == null || cible == null) {
			return false;
		}
		for (Habilitation h : m.getHabilitations()) {
			if (h == cible) {
				return true;
			}
		}
		return false;
	}
}