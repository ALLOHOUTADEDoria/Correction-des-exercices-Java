import java.util.Scanner;
public class Informations{
	
	public static void main(String[] args){
		Scanner sc = new Scanner (System.in);
		System.out.println("Entrez votre prénom : ");
		String prenom = sc.nextLine();
		System.out.println("Entrez votre age : ");
		int age = sc.nextInt();
		System.out.println("Bienvenue " + prenom + ", vous avez " + age + "ans. ");
	}
}	
	
