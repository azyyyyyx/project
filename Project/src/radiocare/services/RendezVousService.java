package radiocare.services;

import radiocare.entities.EquipementImagerie;
import radiocare.entities.RendezVous;
import radiocare.entities.SalleRadiologie;
import radiocare.repositories.EquipementImagerieDAO;
import radiocare.repositories.RendezVousDAO;
import radiocare.repositories.SalleRadiologieDAO;

import java.util.List;

public class RendezVousService {
    private final RendezVousDAO rdvDAO = new RendezVousDAO();
    private final EquipementImagerieDAO equipementDAO = new EquipementImagerieDAO();
    private final SalleRadiologieDAO salleDAO = new SalleRadiologieDAO();
    private final MoteurConflitsService moteurConflits = new MoteurConflitsService();

    public String planifierRendezVous(
            RendezVous rdv,
            double soldeDebiteurPatient,
            boolean contreIndicationMedicale,
            boolean manipHabilite) {

        SalleRadiologie salle = salleDAO.rechercherSalle(rdv.getIdSalle());
        EquipementImagerie equipement = (salle != null)
                ? equipementDAO.rechercherEquipement(salle.getEquipementAttribueID())
                : null;

        String conflit = moteurConflits.verifierConflits(
                rdv,
                rdvDAO.read(),
                equipement,
                salle,
                soldeDebiteurPatient,
                contreIndicationMedicale,
                manipHabilite
        );

        if (conflit != null) {
            return "RDV REFUSÉ -> " + conflit;
        }

        rdvDAO.add(rdv);
        return "RDV planifié avec succès ! (ID: " + rdv.getIdRDV() + ")";
    }

    public List<RendezVous> listerRendezVous() {
        return rdvDAO.read();
    }

    public boolean supprimerRendezVous(int id) {
        return rdvDAO.delete(id);
    }

    public String afficherPlanningHebdomadaire() {
        List<RendezVous> list = rdvDAO.read();
        if (list.isEmpty()) {
            return "Aucun rendez-vous planifié.";
        }
        StringBuilder sb = new StringBuilder("\n--- PLANNING HEBDOMADAIRE ---\n");
        for (RendezVous r : list) {
            SalleRadiologie s = salleDAO.rechercherSalle(r.getIdSalle());
            int idEquipement = (s != null) ? s.getEquipementAttribueID() : -1;

            sb.append(String.format(
                    "[%s %s - Patient #%d - Examen #%d - Salle #%d - Équipement #%d - Médecin #%d - Manip #%d] (%s)\n",
                    r.getDate(),
                    r.getHeureDebut(),
                    r.getIdPatient(),
                    r.getIdExamen(),
                    r.getIdSalle(),
                    idEquipement,
                    r.getIdMedecin(),
                    r.getIdManip(),
                    r.getStatut()
            ));
        }
        return sb.toString();
    }
}