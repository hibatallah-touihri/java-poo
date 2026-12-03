import java.util.Scanner;

public class Exo1PairSigne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un entier : ");
        int n = sc.nextInt();

        // affichage pair/impair
        System.out.print("Le nombre est ");
        if (n % 2 == 0) {
            System.out.print("pair");
        } else {
            System.out.print("impair");
        }

        // affichage positif/negatif/nul
        if (n > 0) {
            System.out.println(" et positif.");
        } else if (n < 0) {
            System.out.println(" et negatif.");
        } else {
            System.out.println(" et nul.");
        }

        sc.close();
    }
}