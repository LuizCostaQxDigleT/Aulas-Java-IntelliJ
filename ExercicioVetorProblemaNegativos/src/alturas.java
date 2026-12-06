import java.util.Locale;
import java.util.Scanner;

public class alturas {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n, nmenores;
		double alturatotal, alturamedia, percentualMenores;

		System.out.print("Quantas pessoas serão digitadas ? ");
		n = sc.nextInt();

		int[] vector = new int[n];

		String[] nomes = new String[n];
		int[] idades = new int[n];
		double[] alturas = new double[n];

		for (int i = 0; i < vector.length; i++) {
			System.out.printf("Dados da %da pessoa:\n", i + 1);
			System.out.print("Nome: ");
			nomes[i] = sc.next();
			System.out.print("Idade: ");
			idades[i] = sc.nextInt();
			System.out.print("Altura: ");
			alturas[i] = sc.nextDouble();
		}
		nmenores = 0;
		alturatotal = 0;
		for (int i = 0; i < vector.length; i++) {
			if (idades[i] < 16) {
				nmenores++;
			}
			alturatotal = alturatotal + alturas[i];
		}

		alturamedia = alturatotal / vector.length;
		percentualMenores = ((double) nmenores / vector.length) * 100.00;
		
		System.out.printf("\nAltura média = %.2f\n", alturamedia);
		System.out.printf("Pessoas com menos de 16 anos: %.1f%%\n", percentualMenores);
		
		for (int i = 0; i < vector.length; i++) {
			if (idades[i] <16) {
				System.out.printf("%s\n", nomes[i]);
			}
		}

		sc.close();
	}

}
