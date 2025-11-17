public class VideoFichier extends Fichier {
   private double duree;

   public VideoFichier(String nom, double taille, String chemin, double duree) {
       super(nom, taille, chemin);
       this.duree = duree;
   }
   @Override
    public void afficherInfo() {
       System.out.println(" ,Video : " + nom);
       System.out.println(" Taille : + taille +");
       System.out.println("Duree : " + dateCreation);
       System.out.println("Créé le : " + dateCreation);
       System.out.println(" Chemin : " + "\n" );
   }
}
