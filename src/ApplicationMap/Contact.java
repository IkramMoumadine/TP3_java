package ApplicationMap;

public class Contact {
	private String nom;
    private String telephone;

    public Contact(String n, String t) {
        this.nom = n;
        this.telephone = t;
    }

    public String getNom() { return this.nom; }
    public String getTelephone() { return this.telephone; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contact)) return false;
        Contact c = (Contact) o;
        return this.nom.equals(c.nom);
    }

    @Override
    public int hashCode() {
        return this.nom.hashCode();
    }

    @Override
    public String toString() {
        return this.nom + " : " + telephone;
    }

}
