import java.util.Scanner;

public class mais_velho {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n, maioridade, posicaomaior;

		System.out.print("QUANTAS PESSOAS PERGUNTADAS? ");
		n = sc.nextInt();

		int[] vect = new int[n];

		String[] nome = new String[n];
		int[] idade = new int[n];

		for (int i = 0; i < vect.length; i++) {
			System.out.printf("Dados da %da pessoa:\n", i + 1);
			System.out.print("Nome: ");
			nome[i] = sc.next();
			System.out.print("Idade: ");
			idade[i] = sc.nextInt();
		}

		maioridade = idade[0];
		posicaomaior = 0;
		
		for (int i = 0; i < vect.length; i++) {
			if (idade[i] > maioridade) {
				maioridade = idade[i];
				posicaomaior = i;
			}
		}
		
		System.out.printf("PESSOA MAIS VELHA: %s\n", nome[posicaomaior]);

		sc.close();
	}
}
