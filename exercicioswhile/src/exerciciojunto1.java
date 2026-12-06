import java.util.Scanner;

public class exerciciojunto1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Digite o primeiro número: ");
		int x = sc.nextInt();
		System.out.println("Digite o segundo número: ");
		int y = sc.nextInt();

		while (x != y) {
			if (x < y) {
				System.out.println("Crescente");
			} else {
				System.out.println("Decrescente");
			}
			System.out.println("Digite o primeiro número: ");
			x = sc.nextInt();
			System.out.println("Digite o segundo número: ");
			y = sc.nextInt();
			}
		System.out.println("Números iguais fim do programa.");

		sc.close();
	}

}
