import java.util.Locale;
import java.util.Scanner;

public class problemaexemplo {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite o tempo usado em minutos:");
		int minutos = sc.nextInt();
		
		double conta = 50.0;
		
		if (minutos > 100) {
			conta += (minutos - 100) * 2;
		}
		System.out.printf("Valor da conta R$ %.2f.%n", conta);
		sc.close();
	}

}
