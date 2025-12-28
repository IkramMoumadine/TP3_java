package ApplicationList;

public class Personne implements Comparable<Personne> {

	private String nom;
    private int age;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    public String getNom() { return nom; }
    public int getAge() { return age; }
    
	@Override
    public boolean equals(Object o) {
        if (this == o) {
        	return true;
        }
        if (!(o instanceof Personne)) {
        	return false;
        }
        
        Personne p = (Personne) o;
        return age == p.age && nom.equals(p.nom);
    }

    @Override
    public int hashCode() {
        return nom.hashCode() + age;
    }

    @Override
    public String toString() {
        return nom + " (" + age + " ans)";
    }
	@Override
	public int compareTo(Personne o) {
		// TODO Auto-generated method stub
		return Integer.compare(this.age, o.age);
	}

}
