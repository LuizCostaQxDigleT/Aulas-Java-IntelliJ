import java.util.Locale;
import java.util.Scanner;

public class maior_posicao {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n, mvalor, posicaomaior;

		System.out.print("Quantos números deseja digitar? ");
		n = sc.nextInt();

		int[] vect = new int[n];

		for (int i = 0; i < vect.length; i++) {
			System.out.print("Digite o " + (i + 1) + "º número: ");
			vect[i] = sc.nextInt();
			System.out.println();
		}

		mvalor = vect[0];
		posicaomaior = 0;

		for (int i = 1; i < vect.length; i++) {
			if (vect[i] > mvalor) {
				mvalor = vect[i];
				posicaomaior = i;
			}
		}
		
		System.out.printf("MAIOR VALOR = %d\n", mvalor);
		System.out.printf("POSIÇÃO DO MAIOR VALOR = %d\n", posicaomaior);
		
		sc.close();
	}

}
