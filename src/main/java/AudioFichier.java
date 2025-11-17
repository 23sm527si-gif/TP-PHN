public class AudioFichier extends Fichier {
    private double duree;

    public AudioFichier(String nom, double taille, String chemin, double duree) {
        super(nom, taille, chemin);
    }

    @Override
    public void afficherInfo() {
        System.out.println(" Audio : " + nom);
        System.out.println(" Durée : " + duree + " seconde ");
        System.out.println("Créé le : " + dateCreation);
        System.out.println("Chemin : " + chemin + "\n");
    }
}
