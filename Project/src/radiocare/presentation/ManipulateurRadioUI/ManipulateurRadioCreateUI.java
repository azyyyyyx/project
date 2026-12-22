package radiocare.presentation.ManipulateurRadioUI;

import java.util.Scanner;
import radiocare.Exception.CinNumberException;
import radiocare.Exception.ShortName;
import radiocare.controllers.ManipulateurRadioController;
import radiocare.entities.ManipulateurRadio;
import radiocare.entities.ManipulateurRadio.Habilitation;

public class ManipulateurRadioCreateUI {
    public static ManipulateurRadio add(ManipulateurRadioController controller) {
        Scanner sc=new Scanner(System.in);
        ManipulateurRadio m=null;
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
            System.out.print("habilitation (irm, scanner, rayon_x) : ");
            Habilitation[] habs=new Habilitation[] {
                Habilitation.valueOf(sc.nextLine().trim().toLowerCase())
            };
            System.out.print("tarif horaire : ");
            double tarif=Double.parseDouble(sc.nextLine().trim());
            System.out.print("statut dispo (true/false) : ");
            boolean dispo=Boolean.parseBoolean(sc.nextLine().trim());
            m=new ManipulateurRadio(cin, nom, prenom, habs, tarif, dispo);
            if(controller!=null) {
                controller.ajouterManipulateur(m);
            }
        } catch(ShortName ex) {
            System.out.println("erreur nom/prénom : "+ex.getMessage());
        } catch(CinNumberException exx) {
            System.out.println("erreur cin : "+exx.getMessage());
        } catch(Exception ex) {
            System.out.println("erreur inattendue : "+ex.getMessage());
        } finally {
            if(m==null) {
                System.out.println("échec de la création. manipulateur par défaut initialisé.");
                m=new ManipulateurRadio(0, null, null, new Habilitation[0], 0, false);
            } else {
                System.out.println("manipulateur ajouté avec succès !");
            }
        }
        return m;
    }
}