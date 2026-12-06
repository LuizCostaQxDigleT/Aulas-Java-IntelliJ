import java.util.Scanner;

public class exercicio6 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Digite o ano:");
		int ano = sc.nextInt();

		if ((ano % 400 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
			System.out.println("Ano BISSEXTO.");
		} else {
			System.out.println("Ano NÃO BISSEXTO.");
		}
		sc.close();
	}
}
