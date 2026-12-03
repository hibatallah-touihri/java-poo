import java.util.Scanner;

public class Exo2MaxDeTrois {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez a, b, c : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // recherche du plus grand avec des if imbriques
        int max;
        if (a >= b) {
            // a est plus grand que b : on le compare a c
            if (a >= c) {
                max = a;
            } else {
                max = c;
            }
        } else {
            // b est plus grand que a : on le compare a c
            if (b >= c) {
                max = b;
            } else {
                max = c;
            }
        }
        System.out.println("Le plus grand est : " + max);

        // message special si des nombres sont egaux
        if (a == b && b == c) {
            System.out.println("Les trois nombres sont egaux.");
        } else if (a == b || a == c || b == c) {
            System.out.println("Deux nombres sont egaux.");
        }

        sc.close();
    }
}