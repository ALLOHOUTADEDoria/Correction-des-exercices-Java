import java.util.Scanner;
public class MoyenneEtDecision {
	
	public static void main(String[] args) {
		int a = 12 ;
		int b = 18 ; 
		int c = 20 ;
		int somme = a + b + c ;
		int moyenne = somme / 3 ;
		System.out.println("La moyenne des trois notes est : " + moyenne);
		if (moyenne >= 10){
			System.out.println("Vous etes admis.");
		}
		else{
			System.out.println("Vous etes ajourné.");
		}
	}
}
		


		