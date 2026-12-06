import java.util.Scanner;

public class exercicioconjunto2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite o primeiro número");
		int x = sc.nextInt();
		System.out.println("Digite o segundo número");
		int y = sc.nextInt();
		int min, max;

		if (x < y) {
			min = x;
			max = y;
		} else {
			min = y;
			max = x;
		}
		int soma = 0;
		for (int i = min + 1; i < max; i++) {
			if (i % 2 != 0) {
				soma = soma + i;
			}
		}
		System.out.println("Soma dos números ímpares:");
		System.out.println(soma);
		sc.close();
	}

}
