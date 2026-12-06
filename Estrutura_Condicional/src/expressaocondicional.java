import java.util.Locale;
import java.util.Scanner;

public class expressaocondicional {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite o preço do produto: ");
		double preco = sc.nextDouble();
		double desconto = (preco < 20.0) ? preco * 0.1 : preco * 0.05;
		
		
		double precodesc = preco - desconto;
		System.out.printf("Preço do desconto: R$%.2f%n",precodesc);
		
		sc.close();

	}

}
