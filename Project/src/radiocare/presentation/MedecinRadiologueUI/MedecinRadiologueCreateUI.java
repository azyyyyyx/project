package radiocare.presentation.MedecinRadiologueUI;

import java.util.Scanner;
import radiocare.Exception.CinNumberException;
import radiocare.Exception.ShortName;
import radiocare.controllers.MedecinRadiologueController;
import radiocare.entities.MedecinRadiologue;
import radiocare.entities.MedecinRadiologue.Specialite;

public class MedecinRadiologueCreateUI {
    public static MedecinRadiologue add(MedecinRadiologueController controller) {
        Scanner sc=new Scanner(System.in);
        MedecinRadiologue m=null;
        try {
            System.out.print("nom : ");
            String nom=sc.nextLine();
            if(nom==null || nom.trim().length()<3) {
                throw new ShortName("le nom est trop court !");
            }
            System.out.print("prénom : ");
            String prenom=sc.nextLine();
            if(prenom==null || prenom.trim().length()<3) {
                throw new ShortName("le prénom est trop court !");
            }
            System.out.print("cin : ");
            int cin=Integer.parseInt(sc.nextLine().trim());
            if(String.valueOf(cin).length()!=8) {
                throw new CinNumberException("erreur : le cin doit comporter exactement 8 chiffres !");
            }
            System.out.print("spécialité (neuroradiologie, osteo, thoracique) : ");
            Specialite spec=Specialite.valueOf(sc.nextLine().trim().toLowerCase());
            System.out.print("tarif % acte : ");
            double pct=Double.parseDouble(sc.nextLine().trim());
            System.out.print("dispo planning (true/false) : ");
            boolean dispo=Boolean.parseBoolean(sc.nextLine().trim());
            m=new MedecinRadiologue(cin, nom, prenom, spec, pct, dispo);
            if(controller!=null) {
                controller.ajouterMedecin(m);
            }
        } catch(ShortName ex) {
            System.out.println("erreur nom/prénom : "+ex.getMessage());
        } catch(CinNumberException exx) {
            System.out.println("erreur cin : "+exx.getMessage());
        } catch(Exception ex) {
            System.out.println("erreur inattendue : "+ex.getMessage());
        } finally {
            if(m==null) {
                System.out.println("échec de la création. médecin par défaut initialisé.");
                m=new MedecinRadiologue(0, null, null, null, 0, false);
            } else {
                System.out.println("médecin ajouté avec succès !");
            }
        }
        return m;
    }
}