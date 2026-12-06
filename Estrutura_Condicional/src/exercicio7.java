import java.util.Scanner;

public class exercicio7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Escolha G = GASOLINA ou A = ALCOOL");
		char tipo = sc.next().toUpperCase().charAt(0);
		System.out.println("Quantidade de Litros:");
		double litros = sc.nextDouble();
		double preco = 0, desconto = 0;

		if (tipo == 'A') {
			preco = 4.0;
			desconto = (litros <= 20) ? 0.03 : 0.05;
		} else if (tipo == 'G') {
			preco = 5.5;
			desconto = (litros <= 20) ? 0.04 : 0.06;
		}
		double valor = litros * preco * (1 - desconto);
		System.out.printf("Valor a pagar: R$ %.2f%n", valor);
		sc.close();
	}

}
