package ListesEtSets;
import java.util.*;

public class TestCollections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 LinkedList<Etudiant> liste = new LinkedList<>();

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
	        
	        liste.add(e1);
	        liste.add(e2);
	        liste.add(e3);
	        liste.add(e4);
	        liste.add(e5);


	        Set<Etudiant> set = new HashSet<>(liste);

	        System.out.println("LinkedList : " + liste);
	        System.out.println("HashSet : " + set);
	        //treeMap
	        TreeMap<Integer, Etudiant> map = new TreeMap<>();

	        map.put(e1.getMatricule(), e1);
	        map.put(e2.getMatricule(), e2);
	        map.put(e3.getMatricule(), e3);
	        map.put(e4.getMatricule(), e4);
	        map.put(e5.getMatricule(), e5);
	        
	        System.out.println("Affichage des étudiants (triés par matricule) ex5 :");

	        for (Map.Entry<Integer, Etudiant> entry : map.entrySet()) {
	            System.out.println(entry.getKey() + " → " + entry.getValue());
	        }

	}

}
