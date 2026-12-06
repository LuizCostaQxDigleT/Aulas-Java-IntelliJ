import java.util.Locale;
import java.util.Scanner;

public class exercicio03 {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite o número de avaliações:");
		int n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			System.out.println("Digite o valor das avaliações");
			double a = sc.nextDouble();
			System.out.println("Digite o valor das avaliações");
			double b = sc.nextDouble();
			System.out.println("Digite o valor das avaliações");
			double c = sc.nextDouble();

			double media = (a * 2 + b * 3 + c * 5) / 10;
			System.out.println("A médias ponderada:");
			System.out.printf("%.1f%n", media);
		}

		sc.close();
	}

}
