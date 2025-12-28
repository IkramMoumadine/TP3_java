package ApplicationMap;
import java.util.*;

public class Annuaire {

	private HashMap<String, Contact> contacts = new HashMap<>();

    public void ajouter(Contact c) {
        this.contacts.put(c.getNom(), c);
    }

    public Contact rechercher(String nom) {
        return this.contacts.get(nom);
    }

    public void afficherTries() {
        TreeMap<String, Contact> treeMap = new TreeMap<>(contacts);
        treeMap.values().forEach(System.out::println);
    }

    public void supprimer(String nom) {
    	this.contacts.remove(nom);
    }
    
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Annuaire a = new Annuaire();
        a.ajouter(new Contact("Mehdi", "0612312312"));
        a.ajouter(new Contact("Ahmed", "0646454645"));
        a.ajouter(new Contact("Lina", "0698769876"));
        System.out.println("Annuaire triée par nom :");
        a.afficherTries();
        System.out.println("Recherche : " + a.rechercher("Lina"));
        a.supprimer("Ahmed");
        System.out.println("Annuaire après suppression de Ahmed :");
        a.afficherTries();

	}

}
