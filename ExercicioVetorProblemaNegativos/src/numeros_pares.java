import java.util.Locale;
import java.util.Scanner;

public class numeros_pares {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n, qtdpares;

		System.out.print("Quantos números deseja digitar ? ");
		n = sc.nextInt();

		int[] vec = new int[n];

		for (int i = 0; i < vec.length; i++) {
			System.out.print("Digite um número: ");
			vec[i] = sc.nextInt();
		}

		System.out.println("\nNÚMEROS PARES:");

		qtdpares = 0;

		for (int i = 0; i < vec.length; i++) {
			if (vec[i] % 2 == 0) {
				System.out.printf("%d  ", vec[i]);
				qtdpares++;
			}
		}
		
		System.out.printf("\n\nQUANTIDADE DE PARES = %d\n", qtdpares);

		sc.close();
	}

}
