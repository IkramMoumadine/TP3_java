package ApplicationList;
import java.util.*;
public class TestList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Personne> personnes = new ArrayList<>();

        personnes.add(new Personne("Rayan", 30));
        personnes.add(new Personne("Wiam", 18));
        personnes.add(new Personne("Ahmed", 20));
        personnes.add(new Personne("Lina", 24));
        personnes.add(new Personne("Mehdi", 21));

        System.out.println("Liste non triée :");
        System.out.println(personnes);

        Collections.sort(personnes);
        System.out.println("Liste triée par âge :");
        System.out.println(personnes);

        Personne p1 = new Personne("Sara", 19);
        System.out.println("Sara existe ? " + personnes.contains(p1));
        Personne p2 = new Personne("Wiam", 18);
        System.out.println("Sara existe ? " + personnes.contains(p2));
        
        personnes.remove(p2);
        System.out.println("Liste après suppression de Wiam :");
        System.out.println(personnes);

	}

}
