import java.util.Scanner;

public class Exo4Somme1aN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez n : ");
        int n = sc.nextInt();

        // verification : n doit etre positif
        if (n <= 0) {
            System.out.println("Erreur : n doit etre un entier positif.");
        } else {
            // calcul de la somme de 1 a n avec une boucle for
            int somme = 0;
            for (int i = 1; i <= n; i++) {
                somme += i;
            }
            System.out.println("Somme = " + somme);

            // moyenne 
            double moyenne = (double) somme / n;
            System.out.println("Moyenne = " + moyenne);
        }

        sc.close();
    }
}