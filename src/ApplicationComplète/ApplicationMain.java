package ApplicationComplète;
import ListesEtSets.Etudiant;
import GestionAvecMap.Groupe;
public class ApplicationMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Groupe g1 = new Groupe("G1");
        Groupe g2 = new Groupe("G2");
        
        Etudiant e1 = new Etudiant(1, "Ahmed");
        e1.addNote(15); e1.addNote(17);
        Etudiant e2 = new Etudiant(2, "Mehdi");
        e2.addNote(18); e2.addNote(14);
        Etudiant e3 = new Etudiant(3, "Lina");
        e3.addNote(12); e3.addNote(16);
        Etudiant e4 = new Etudiant(4, "Ahlam");
        e4.addNote(20); e4.addNote(18);
        Etudiant e5 = new Etudiant(5, "Aya");
        e5.addNote(9); e5.addNote(15);
        
        g1.ajouterEtudiant(e1);
        g1.ajouterEtudiant(e2);

        g2.ajouterEtudiant(e3);
        g2.ajouterEtudiant(e4);
        g2.ajouterEtudiant(e5);

        GestionGroupes gestion = new GestionGroupes();
        gestion.ajouterGroupe(g1);
        gestion.ajouterGroupe(g2);

        gestion.trierGroupesParEffectif();
        gestion.afficherMoyennesGroupes();
        gestion.rechercherEtudiantGlobal(4);
	}

}
