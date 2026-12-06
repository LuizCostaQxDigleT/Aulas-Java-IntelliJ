import java.util.Scanner;

public class exercicio1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Digite sua idade:");
		int idade = sc.nextInt();

		if (idade < 16) {
			System.out.println("Não eleitor.");
		} else if ((idade >= 16 && idade <= 17)|| idade >70) {
			System.out.println("Eleitor facultativo.");
		} else {
			System.out.println("Eleitor obrigatório.");
		}
		
		sc.close();

	}

}
