import java.util.Scanner;

public class PlusPetitEntier {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le premier entier : ");
        int nombre1 = scanner.nextInt();
		System.out.print("Entrez le deuxième entier : ");
        int nombre2 = scanner.nextInt();

        if (nombre1 < nombre2) {
            System.out.println("Le plus petit entier est : " + nombre1);
        } else if (nombre2 < nombre1) {
            System.out.println("Le plus petit entier est : " + nombre2);
        } else {
            System.out.println("Les deux entiers sont égaux.");
        }
	}
}	

