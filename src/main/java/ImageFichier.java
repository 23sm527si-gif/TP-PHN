public class ImageFichier extends Fichier {
    private String resolution;

    public ImageFichier(String nom, double taille, String chemin, String resolution) {
        super(nom, taille, chemin);
        this.resolution = resolution;
    }

    @Override
    public void afficherInfo() {
        System.out.println(" Image : " + nom);
        System.out.println(" Taille : "+ taille + " Mo ");
        System.out.println("Resolution : + dateCreation");
        System.out.println("Chemin : " + chemin + "\n");
    }
}
