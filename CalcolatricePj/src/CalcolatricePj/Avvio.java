package CalcolatricePj;

public class Avvio {

	public static void main(String[] args) {
		int scelta=0;
		double num1=0;
		double num2=0;
		// Primo accoppiamento: Avvio-GestoreIO
		GestoreIO view= new GestoreIO();
		// Secondo accoppiamento: Avvio-Calcolatrice
		Calcolatrice calc= new Calcolatrice();

		do {
			view.menu();
			scelta=view.leggiIntero("Scegli un operazione: ");
			if(scelta>=1 && scelta<=5  ) {
				num1= view.leggiDouble("Inserisci un numero: ");
				num2= view.leggiDouble("Inserisci un numero: ");
			}
			switch(scelta) {
			case 1:
				calc.somma(num1, num2);
				view.leggiStringa("Premi invio per continuare...");
				break;
			case 2:
				calc.sottrazione(num1, num2);
				view.leggiStringa("Premi invio per continuare...");
				break;
			case 3:
				calc.prodotto(num1, num2);
				view.leggiStringa("Premi invio per continuare...");
				break;
			case 4:
				calc.divisione(num1, num2);
				view.leggiStringa("Premi invio per continuare...");
				break;
			case 5:
				calc.resto(num1, num2);
				view.leggiStringa("Premi invio per continuare...");
				break;
			case 6:
				System.out.println("Esci dal programma!!!");
				break;
			default:
				System.err.println("Scelta non pervenuta!");
			}

		}while(scelta!=6);


	}

}