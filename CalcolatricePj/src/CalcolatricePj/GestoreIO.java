package CalcolatricePj;
import java.util.Scanner; // Ho importato la libreria java util scanner per importare il metodo scanner 

public class GestoreIO {
	String leggiStringa(String suggerimento) {
		System.out.println(suggerimento);
		//Instanzio l'oggetto Scanner per fare gli input dinamici
		Scanner input=new Scanner(System.in);
		return input.nextLine(); // nextLine() è il metodo che fa fare l'input dinamico
	}
	int leggiIntero(String suggerimento) { // Intero
		System.out.println(suggerimento);
		Scanner input= new Scanner(System.in);
		return Integer.parseInt(input.nextLine()); // nextLine è una stringa, quindi va convertito in intero
		
	}
	double leggiDouble(String suggerimento) { // Decimale
		System.out.println(suggerimento);
		Scanner input= new Scanner(System.in);
		return Double.parseDouble(input.nextLine());// nextLine è una stringa, quindi va convertito in decimale
	
	}
	void menu() {
		System.out.println("********MENU********");
		System.out.println("1)Somma");
		System.out.println("2) Sottrazione");
		System.out.println("3) Prodotto");
		System.out.println("4) Divisione");
		System.out.println("5) Resto");
		System.out.println("6) Esci");
		System.out.println("********************");
	}

}
