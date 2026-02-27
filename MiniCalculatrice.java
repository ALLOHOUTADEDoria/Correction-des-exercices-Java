import java.util.Scanner;
public class MiniCalculatrice {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Entrez le premier nombre : ");
		double a = sc.nextDouble();
		System.out.println("Entrez le deuxième nombre : ");
		double b = sc.nextDouble();
		System.out.println("choisissez l'opération ( + , - , * , / ) : ");
		char operation = sc.next().charAt(0);
		double resultat ; 
		switch (operation) {
			case '+' :
				resultat = a + b ;
				System.out.println(a + "+" + b + "=" + resultat);
				break ;
			case '-' :
				resultat = a - b ;
				System.out.println(a + "-" + b + "=" + resultat);
				break ;
			case '*' : 
				resultat = a * b ;
				System.out.println(a + '*' + b + "=" + resultat);
				break ;
			case '/' :
				if (b != 0){
					resultat = a / b ;
					System.out.println(a + '/' + b + "=" + resultat);
				}
				else {
					System.out.println("Erreur");
				}
				break ;
		}
	}
}	