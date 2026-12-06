package application;

import java.util.Locale;
import java.util.Scanner;

import entities.CurrencyConverter;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		CurrencyConverter converter = new CurrencyConverter();

		System.out.print("Cotação do dólar hoje R$: ");
		converter.dollarPrice = sc.nextDouble();
		System.out.println();
		
		System.out.print("Quantos dólares gostaria de comprar: ");
		converter.dollar = sc.nextDouble();
		System.out.println();
		
		System.out.printf("Valor total com IOF: R$%.2f%n", converter.Reais());

		sc.close();
	}

}
