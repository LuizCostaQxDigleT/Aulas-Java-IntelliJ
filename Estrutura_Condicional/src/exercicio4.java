import java.util.Scanner;

public class exercicio4 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner ( System.in);
		double comissao;
		System.out.println("Digite o valor total das vendas:");
		double totalvendas = sc.nextDouble();
		
		if (totalvendas <= 1000) {
			comissao = totalvendas * 0.05;
			System.out.printf("Comissão: R$%.2f%n", comissao);
		}else if(totalvendas > 1000 && totalvendas <= 5000) {
			comissao = totalvendas * 0.075;
			System.out.printf("Comissão: R$%.2f%n", comissao);
		}else {
			comissao = totalvendas * 0.10;
			System.out.printf("Comissão: R$%.2f%n", comissao);
		}
		
		
		sc.close();
		
	}

}
