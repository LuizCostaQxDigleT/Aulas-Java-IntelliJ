import java.util.Locale;
import java.util.Scanner;

public class exercicio04 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		
		System.out.println("Digite o número de divisões:");
		int n = sc.nextInt();


		for (int i = 0; i < n; i++) {
			System.out.println("Digite o primeiro número:");
			int a = sc.nextInt();
			System.out.println("Digite o segundo número:");
			int b = sc.nextInt();
			if (b == 0) {
				System.out.println("Divisão impossível.");
			}
			else {
				System.out.println("Resultado da divisão:");
				double div = (double) a / b;
				System.out.printf("%.1f%n", div);
			}
		}

		sc.close();
	}

}
