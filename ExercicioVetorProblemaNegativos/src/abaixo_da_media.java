import java.util.Locale;
import java.util.Scanner;

public class abaixo_da_media {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n;
		double soma, media;

		System.out.print("Quantos elementos vão ter o vetor A? ");
		n = sc.nextInt();

		double[] vect = new double[n];

		for (int i = 0; i < vect.length; i++) {
			System.out.print("Digite o " + (i + 1) + "º número do vetor: ");
			vect[i] = sc.nextDouble();
		}

		soma = 0;
		for (int i = 0; i < vect.length; i++) {
			soma = soma + vect[i];
		}

		media = soma / n;

		System.out.printf("\nMÉDIA DO VETOR = %.3f\n", media);
		System.out.println("ELEMENTOS ABAIXO DA MÉDIA: ");

		for (int i = 0; i < vect.length; i++) {
			if (vect[i] < media) {
				System.out.printf("%.1f\n", vect[i]);
			}
		}

		sc.close();
	}

}
