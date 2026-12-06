import java.util.Scanner;

public class exercicio_for {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Informe a quantidade de repetições:");
		int N = sc.nextInt();
		int soma = 0;

		for (int i = 0; i < N; i++) {
			System.out.println("Informe o número:");
			int x = sc.nextInt();
			soma = soma + x;
		}
		System.out.println("Soma dos números digitados: " + soma);

		sc.close();
	}

}
