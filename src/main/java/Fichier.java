import java.time.LocalDateTime;
public abstract class Fichier{
    protected String nom;
    protected double taille;
    protected LocalDateTime dateCreation;
    protected String chemin;

    public Fichier(String nom, double taille, String chemin) {
        this.nom = nom;
        this.taille = taille;
        this.chemin = chemin;
        this.dateCreation = LocalDateTime.now();
    }
    public abstract void afficherInfo();

    public String getNom() { return nom; }
    public double getTaille() { return taille; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public String getChemin(){ return chemin; }
}