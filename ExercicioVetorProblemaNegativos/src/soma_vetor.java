import java.util.Locale;
import java.util.Scanner;

public class soma_vetor {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n;

		System.out.print("Quantos números você vai digitar? ");
		n = sc.nextInt();

		int[] vector = new int[n];

		for (int i = 0; i < vector.length; i++) {
			System.out.print("Digite um número: ");
			vector[i] = sc.nextInt();
		}
		System.out.print("NÚMEROS DIGITADOS = ");
		for (int i = 0; i < vector.length; i++) {
			System.out.print(vector[i] + " ");
			}
		System.out.println();

		double soma = 0;
		for (int i = 0; i < n; i++) {
			soma = soma + vector[i];
		}
		System.out.println("RESULTADO DA SOMA DOS NÚMEROS: " + soma);

		double avg = soma / vector.length;
		System.out.printf("MÉDIA DOS NUMEROS DIGITADOS: %.2f%n", avg);

		sc.close();

	}

}
