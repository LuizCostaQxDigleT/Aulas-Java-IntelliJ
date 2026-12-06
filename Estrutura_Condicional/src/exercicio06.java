import java.util.Locale;
import java.util.Scanner;

public class exercicio06 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Digite um número:");
		double numero = sc.nextDouble();
		
		if (numero < 0.0 || numero > 100) {
			System.out.println("Fora de intervalo.");
		}
		else if (numero <= 25.0) {
			System.out.println("Intervalo [0 a 25]");
		}
		else if (numero <= 50.0) {
			System.out.println("Intervalo [25 a 50]");
		}
		else if (numero <= 75.0) {
			System.out.println("Intervalo [50 a 75]");
		}
		else {
			System.out.println("Intervalo [75 a 100]");
		}
		
		sc.close();

	}

}
