//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int totalWords = 0; // Compteur total de mots

        try {
            // Création du scanner pour lire le fichier
            File file = new File("texte.txt");
            Scanner fileScanner = new Scanner(file);

            // Lecture du fichier ligne par ligne
            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();

                // Supprimer les espaces inutiles
                line = line.trim();

                // Vérifier que la ligne n’est pas vide
                if (!line.isEmpty()) {
                    // Séparer la ligne en mots à partir des espaces
                    String[] words = line.split("\\s+");

                    // Ajouter le nombre de mots de la ligne
                    totalWords += words.length;
                }
            }

            fileScanner.close();

            // Affichage du résultat final
            System.out.println("Nombre total de mots : " + totalWords);

        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé.");
        }
    }
}