import java.util.Scanner;

public class Exo3Calculatrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // lecture des deux nombres
        System.out.print("Entrez x : ");
        double x = sc.nextDouble();
        System.out.print("Entrez y : ");
        double y = sc.nextDouble();

        // lecture de l'operateur
        System.out.print("Operateur (+,-,*,/) : ");
        char op = sc.next().charAt(0);

        // choix du calcul avec switch-case
        switch (op) {
            case '+':
                System.out.println("Resultat : " + (x + y));
                break;
            case '-':
                System.out.println("Resultat : " + (x - y));
                break;
            case '*':
                System.out.println("Resultat : " + (x * y));
                break;
            case '/':
                if (y == 0) {
                    System.out.println("Erreur : la division par zero est impossible.");
                } else {
                    System.out.println("Resultat : " + (x / y));
                }
                break;
            default:
                System.out.println("Operateur invalide.");
        }

        sc.close();
    }
}