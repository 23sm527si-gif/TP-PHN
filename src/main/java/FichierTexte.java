public class FichierTexte extends Fichier {
    private String encodage;

    public FichierTexte(String nom, double taille, String chemin, String encodage) {
        super(nom, taille, chemin);
        this.encodage = encodage;
    }

    @Override
    public void afficherInfo() {
        System.out.println("Fichier texte : " + this.nom);
        System.out.println("Taille : " + this.taille + " Mo");
        System.out.println("Encodage : " + this.encodage);
        System.out.println("Créé le : " + this.dateCreation);
        System.out.println("Chemin : " + this.chemin + "\n");
    }
}

