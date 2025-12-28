package ApplicationSet;
import java.util.*;

import ApplicationList.Personne;

public class TestSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Personne p1 = new Personne("Rania", 30);
        Personne p2 = new Personne("Wiam", 18);
        Personne p3 = new Personne("Ahmed", 20);
        Personne p4 = new Personne("Lina", 24);
        Personne p5 = new Personne("Mehdi", 21);

        Set<Personne> hashSet = new HashSet<>();
        Set<Personne> treeSet = new TreeSet<>();

        Collections.addAll(hashSet, p1, p2, p3, p4, p5);
        Collections.addAll(treeSet, p1, p2, p3, p4, p5);

        System.out.println("HashSet : " + hashSet);
        System.out.println("TreeSet (âge croissant) : " + treeSet);

        TreeSet<Personne> treeSetNomDesc =
            new TreeSet<>((a, b) -> b.getNom().compareTo(a.getNom()));

        treeSetNomDesc.addAll(hashSet);
        System.out.println("TreeSet (nom décroissant) : " + treeSetNomDesc);
		

	}

}
