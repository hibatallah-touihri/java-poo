import java.util.Random;
import java.util.Scanner;

public class Exo5MenuBoucles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int choix;

        do {
            System.out.println();
            System.out.println("===== MENU =====");
            System.out.println("1 - Compter de 1 a 10");
            System.out.println("2 - Afficher les nombres pairs jusqu'a 20");
            System.out.println("3 - Jeu : deviner un nombre mystere (1..10)");
            System.out.println("4 - Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    // option 1 : boucle for de 1 a 10
                    for (int i = 1; i <= 10; i++) {
                        System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 2:
                    // option 2 : boucle while uniquement les nombres pairs
                    int i = 2;
                    while (i <= 20) {
                        System.out.print(i + " ");
                        i += 2;
                    }
                    System.out.println();
                    break;

                case 3:
                    // option 3 : jeu du nombre mystere
                    int secret = rand.nextInt(10) + 1;
                    System.out.println("J'ai choisi un nombre entre 1 et 10.");
                    while (true) {
                        System.out.print("Votre proposition : ");
                        int proposition = sc.nextInt();
                        if (proposition < secret) {
                            System.out.println("Trop petit");
                        } else if (proposition > secret) {
                            System.out.println("Trop grand");
                        } else {
                            System.out.println("Bravo, vous avez trouve !");
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide, entrez un nombre entre 1 et 4.");
            }
        } while (choix != 4);

        sc.close();
    }
}