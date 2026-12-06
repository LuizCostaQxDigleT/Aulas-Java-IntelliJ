import java.util.Scanner;

public class exercicio2 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		
		System.out.println("Digite o primeiro número: ");
		int a = sc.nextInt();
		System.out.println("Digite o segundo número: ");
		int b = sc.nextInt();
		System.out.println("Digite o terceiro número: ");
		int c = sc.nextInt();
		
		int maior = a;
		
		if (b > maior) maior = b;
		if (c > maior) maior = c;
		
		System.out.println("MAIOR número digitado = "+ maior);
		
		sc.close();
		
		
		
	}

}
