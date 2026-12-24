package radiocare.repositories;

import java.util.ArrayList;
import radiocare.entities.MedecinRadiologue;

public class MedecinRadiologueDAO {
	private ArrayList<MedecinRadiologue> medecins = new ArrayList<>();

	public void create(MedecinRadiologue m) {
		medecins.add(m);
	}

	public MedecinRadiologue rechercherMedecin(int idMedecin) {
		for (MedecinRadiologue m : medecins) {
			if (m.getIdMedecin() == idMedecin) {
				return m;
			}
		}
		return null;
	}

	public ArrayList<MedecinRadiologue> read() {
		return new ArrayList<>(medecins);
	}

	public void update(MedecinRadiologue m) {
		for (int i = 0; i < medecins.size(); i++) {
			if (medecins.get(i).getIdMedecin() == m.getIdMedecin()) {
				medecins.set(i, m);
				return;
			}
		}
	}

	public void delete(int idMedecin) {
		for (int i = 0; i < medecins.size(); i++) {
			if (medecins.get(i).getIdMedecin() == idMedecin) {
				medecins.remove(i);
				return;
			}
		}
	}

	public void changerDisponibilite(int idMedecin, boolean disponible) {
		MedecinRadiologue m = rechercherMedecin(idMedecin);
		if (m == null) {
			throw new IllegalArgumentException("Médecin n'existe pas");
		}
		m.setDispoPlanning(disponible);
	}
}