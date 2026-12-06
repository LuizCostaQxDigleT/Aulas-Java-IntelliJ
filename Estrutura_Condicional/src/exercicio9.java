import java.util.Locale;
import java.util.Scanner;

public class exercicio9 {
	
	public static void main (String [] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		System.out.println("Digite a quantidade de horas:");
		int horas = sc.nextInt();
		int total = 0;

		if(horas <=2) {
			total = horas * 5;
		} else if (horas<= 5) {
			total = 2 * 5 + (horas - 2) * 4;
		} else {
			total = 2 * 5 + 3 * 4 + (horas - 5) * 3;
		}
		System.out.printf("Total a pagar R$%.2f",(double) total);
		sc.close();
	}

}
