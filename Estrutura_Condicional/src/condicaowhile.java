import java.util.Scanner;

public class condicaowhile {
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite os números da soma, 0 para parar:");
		int x = sc.nextInt();
		int soma = 0;
		
		
		while (x != 0) {
			soma = soma + x;
			System.out.println("Proximo número:");
			x = sc.nextInt();
		}
		System.out.println("Resultado da soma: "+ soma);
		
		sc.close();
	}

}
