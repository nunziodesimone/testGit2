package CalcolatricePj;
// i metodi muoiono non appena terminano le istruzioni al loro interno
public class Calcolatrice {

	void somma(double n1, double n2) {// gli argomenti di un metodo hanno lo stesso ciclo di  vita dell'argomento stesso
		System.out.println("Somma: "+(n1+n2));
		}
	void sottrazione(double n1, double n2) {
		System.out.println("Sottrazione: "+(n1-n2));
	}
	void prodotto(double n1, double n2) {
		System.out.println("Prodotto: "+(n1*n2));
	}
	void divisione(double n1, double n2) {
		System.out.println("Divisione: "+(n1/n2));
	}
	void resto(double n1, double n2) {
		System.out.println("Resto: "+(n1%n2));
	}
	
	
}
