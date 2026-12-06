import java.util.Locale;
import java.util.Scanner;

public class media_pares {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n = 0, npar = 0, somapar = 0;
		double mediapar;

		System.out.print("Quantos elementos vão ter o vetor? ");
		n = sc.nextInt();

		int[] vect = new int[n];

		for (int i = 0; i < vect.length; i++) {
			System.out.printf("Digite o " + (i + 1) + "º número do vetor: ");
			vect[i] = sc.nextInt();
		}

		for (int i = 0; i < vect.length; i++) {
			if (vect[i] % 2 == 0) {
				somapar = somapar + vect[i];
				npar++;
			}
		}

		if (npar == 0) {
			System.out.println("NENHUM NÚMERO PAR");
		} else {
			mediapar = (double) somapar / npar;
			System.out.printf("MEDIA DOS PARES = %.1f\n", mediapar);
		}

		sc.close();
	}

}
