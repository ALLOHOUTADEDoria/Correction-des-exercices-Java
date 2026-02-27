import java.util.Scanner;
public class Age {
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Entrez votre age : " );
		int age = sc.nextInt();
		if (age < 18 ){
			System.out.println("Vous etes mineur(e).");
		}
		else {
			System.out.println("Vous etes majeur(e).");
		}
	}
}	