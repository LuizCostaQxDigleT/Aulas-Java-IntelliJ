import java.util.Locale;
import java.util.Scanner;

public class exerciciojunto2 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite a primeira idade:");
		int idade = sc.nextInt();
		int soma = 0;
		int cont = 0;

		while (idade >= 0) {
			soma = soma + idade;
			cont = cont + 1;
			System.out.println("Digite a proxima idade:");
			idade = sc.nextInt();
		}
		if (cont > 0) {
			double media = (double) soma / cont;
			System.out.printf("Media das idades: %.2f%n", media);
		}
		else {
			System.out.println("Impossível calcular.");
		}

		sc.close();
	}

}
