import java.util.Locale;
import java.util.Scanner;

public class exercicio04 {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);

		Scanner sc = new Scanner(System.in);

		double funcionario, ht, vh, salario;
		
		funcionario = sc.nextInt();
		ht = sc.nextDouble();
		vh = sc.nextDouble();
		
		salario = vh * ht;
		
		System.out.println("Matricula do funcionário: " + funcionario);
		System.out.printf("Salário: %.2f%n", salario);
		
		sc.close();
		

	}

}
