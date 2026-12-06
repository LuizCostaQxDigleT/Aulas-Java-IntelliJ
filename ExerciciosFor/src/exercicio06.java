import java.util.Scanner;

public class exercicio06 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Digite um número:");
		int n = sc.nextInt();
		System.out.println("Divisores até o numero escolhido:");
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				System.out.println(i);
			}
		}

		sc.close();
	}

}
