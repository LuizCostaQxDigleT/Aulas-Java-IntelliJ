import java.util.Scanner;

public class soma_vetores {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n;

		System.out.print("QUANTOS VALORES DEVEM TER CADA VETOR? ");
		n = sc.nextInt();

		int[] a = new int[n];
		int[] b = new int[n];
		int[] c = new int[n];

		for (int i = 0; i < a.length; i++) {
			System.out.print("Digite o " + (i + 1) + "º número do vetor A: ");
			a[i] = sc.nextInt();
		}
		for (int i = 0; i < b.length; i++) {
			System.out.print("Digite o " + (i + 1) + "º número do vetor B: ");
			b[i] = sc.nextInt();
		}		
		for (int i = 0; i < c.length; i++) {
			c[i] = a[i] + b[i];
		}
		
		System.out.println("Vetor resultante:");
		
		for (int i = 0; i < c.length; i++) {
			System.out.printf("%d\n", c[i]);
		}

		sc.close();
	}

}
