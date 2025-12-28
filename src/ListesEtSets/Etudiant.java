package ListesEtSets;
import java.util.ArrayList;

public class Etudiant {
	
	private int matricule;
    private String nom;
    private ArrayList<Double> notes = new ArrayList<>();

    public Etudiant(int mat, String n) {
        this.matricule = mat;
        this.nom = n;
    }

    public void addNote(double n) {
        this.notes.add(n);
    }

    public double calculerMoyenne() {
        double sum = 0;
        for (double n : notes) {
        	sum += n;
        }
        return sum / this.notes.size();
    }

    public int getMatricule() { return this.matricule; }

    @Override
    public boolean equals(Object o) {
        return o instanceof Etudiant e && this.matricule == e.matricule;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(matricule);
    }

    @Override
    public String toString() {
        return nom + " (" + matricule + ") Moy=" + calculerMoyenne();
    }
}
