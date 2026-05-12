import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Variable pour stocker le nombre total de mots
        int nbTotalDeMot = 0;

        try {
            // Création d'un objet File représentant le fichier à lire
            File file = new File("test.txt");

            // Scanner pour lire le contenu du fichier
            Scanner scanner = new Scanner(file);

            // Boucle pour lire le fichier ligne par ligne
            while (scanner.hasNextLine()) {

                // Lire une ligne complète
                String line = scanner.nextLine();

                // Supprimer les espaces inutiles au début et à la fin
                if (!line.trim().isEmpty()) {

                    // Découper la ligne en mots en utilisant l'espace comme séparateur
                    String[] words = line.trim().split(" ");

                    // Ajouter le nombre de mots trouvés dans cette ligne
                    nbTotalDeMot += words.length;
                }
            }

            // Fermer le scanner pour libérer les ressources
            scanner.close();

            // Afficher le résultat
            System.out.println("Nombre total de mots : " + nbTotalDeMot);

        } catch (FileNotFoundException e) {

            // Ce bloc s'exécute si le fichier n'est pas trouvé
            System.out.println("Fichier non trouvé !");
        }
    }
}