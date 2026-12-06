import java.util.Locale;
import java.util.Scanner;

public class exercicio8 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);


		System.out.println("Escolha C = Celsius ou F = Fahrenheit:");
		char tipo = sc.next().toUpperCase().charAt(0);
		System.out.println("Digite a temperatura:");
		double temperatura = sc.nextDouble();
		double resultado = 0.0;

		if (tipo == 'C') {
			resultado = (temperatura - 32) * 5 / 9;
			System.out.println("Temperatura em Fahrenheit "+ temperatura +".");
		} else if (tipo == 'F') {
			resultado = (temperatura * 9 / 5) + 32;
			System.out.println("Temperatura em Celsius "+ temperatura +".");			
		}
		System.out.printf("Temperatura equivalente: %.2f", resultado);

		sc.close();
	}

}
