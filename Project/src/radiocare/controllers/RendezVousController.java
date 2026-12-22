package radiocare.controllers;

import radiocare.entities.RendezVous;
import radiocare.services.RendezVousService;

import java.util.List;

public class RendezVousController {
    private final RendezVousService service = new RendezVousService();

    public String planifierRendezVous(
            RendezVous rdv,
            double soldeDebiteurPatient,
            boolean contreIndicationMedicale,
            boolean manipHabilite) {
        return service.planifierRendezVous(rdv, soldeDebiteurPatient, contreIndicationMedicale, manipHabilite);
    }

    public List<RendezVous> getTousLesRendezVous() {
        return service.listerRendezVous();
    }

    public String getPlanningHebdomadaire() {
        return service.afficherPlanningHebdomadaire();
    }

    public boolean supprimerRendezVous(int id) {
        return service.supprimerRendezVous(id);
    }
}