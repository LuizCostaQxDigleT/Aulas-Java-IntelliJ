import java.util.Locale;
import java.util.Scanner;

public class entradada_dados {
	
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		String x;
		int y;
		double z;
		x = sc.next();
		y = sc.nextInt();
		z = sc.nextDouble();
		System.out.println("Dados digitados:");
		System.out.printf("Nome: %s.%n", x);
		System.out.printf("Idade: %d anos.%n", y);
		System.out.printf("Nota final: %.2f", z);
		
		sc.close();
		
		
	}
	

}
