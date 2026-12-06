import java.util.Locale;
import java.util.Scanner;

public class negativos {

	public static void main (String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		int n;
		
		System.out.print("Quantos números você vai digitar ? ");
		n = sc.nextInt();
		
		int[] vector = new int[n];
		
		for (int i=0; i < vector.length; i++) {
			System.out.print("Digite um número: ");
			vector[i] = sc.nextInt();
		}
		
		System.out.println("NÚMEROS NEGATIVOS:");
		
		for (int i = 0; i < vector.length; i++) {
			if (vector[i] < 0) {
				System.out.printf("%d%n", vector[i]);
			}
		}
		
		sc.close();
	}
}
