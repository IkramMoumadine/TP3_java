package ApplicationComplète;
import java.util.TreeMap;
import GestionAvecMap.Groupe;
import ListesEtSets.Etudiant;


public class GestionGroupes {
	private TreeMap<String, Groupe> groupes = new TreeMap<>();

    public void ajouterGroupe(Groupe g) {
        groupes.put(g.getNom(), g);
    }

    public Groupe rechercherGroupe(String nom) {
        return groupes.get(nom);
    }

    public void trierGroupesParEffectif() {
        groupes.values().stream()
                .sorted((g1, g2) -> Integer.compare(g2.getEffectif(), g1.getEffectif()))
                .forEach(System.out::println);
    }
    
    public void afficherMoyennesGroupes() {
        for (Groupe g : groupes.values()) {
            System.out.println(g.getNom() + " → Moyenne = " + g.moyenneGroupe());
        }
    }
    
    
    public void rechercherEtudiantGlobal(int matricule) {
        for (Groupe g : groupes.values()) {
            Etudiant e = g.rechercherEtudiant(matricule);
            if (e != null) {
                System.out.println("Étudiant trouvé dans " + g.getNom() + " : " + e);
                return;
            }
        }
        System.out.println("Étudiant non trouvé");
    }

    

    
}
