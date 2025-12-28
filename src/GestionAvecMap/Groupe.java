package GestionAvecMap;
import java.util.HashMap;
import ListesEtSets.Etudiant;
public class Groupe {
	private String nom;
    private HashMap<Integer, Etudiant> etudiants;

    public Groupe(String nom) {
        this.nom = nom;
        this.etudiants = new HashMap<>();
    }

    public String getNom() {
        return nom;
    }

    public void ajouterEtudiant(Etudiant e) {
        etudiants.put(e.getMatricule(), e);
    }

    public Etudiant rechercherEtudiant(int matricule) {
        return etudiants.get(matricule);
    }

    public void supprimerEtudiant(int matricule) {
        etudiants.remove(matricule);
    }

    public HashMap<Integer, Etudiant> getEtudiants() {
        return etudiants;
    }

    public int getEffectif() {
        return etudiants.size();
    }

    public double moyenneGroupe() {
        double somme = 0;
        for (Etudiant e : etudiants.values()) {
            somme += e.calculerMoyenne();
        }
        return etudiants.isEmpty() ? 0 : somme / etudiants.size();
    }

    @Override
    public String toString() {
        return "Groupe " + nom + " (" + getEffectif() + " étudiants)";
    }
}
