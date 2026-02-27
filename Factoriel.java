import java.util.Scanner;

public class Factoriel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez un entier positif : ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Erreur : veuillez entrer un entier positif.");
        } else {
            long factoriel = 1;

            for (int i = 1; i <= n; i++) {
                factoriel *= i;
            }
			
            System.out.println("Le factoriel de " + n + " est : " + factoriel);
		}
	}
}	