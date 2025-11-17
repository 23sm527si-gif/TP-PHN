//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Fichier texte = new FichierTexte("document.txt", 0.5, "/docs", "UTF-8");
        Fichier image = new ImageFichier("photo.jpg", 2.4, "/images", "1920*100");
        Fichier video = new VideoFichier("film.mp4", 700, "/videos", 7200);
        Fichier audio = new AudioFichier("musique.mp3", 5, "/audio", 240);

        texte.afficherInfo();
        image.afficherInfo();
        video.afficherInfo();
        audio.afficherInfo();

    }
}