import java.util.Scanner;

public class exercicio01 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int numero;
		System.out.println("Digite o número desejado:");
		numero = sc.nextInt();
		
		if (numero < 0) {
			System.out.println("Negativo");
		}
		else {
			System.out.println("Positivo");
		}
	
		sc.close();

	}

}
