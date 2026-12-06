import java.util.Locale;
import java.util.Scanner;

public class exercicio05 {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);

		Scanner sc = new Scanner(System.in);

		int codpeca, codpeca1, numpeca, numpeca2;
		double valorunit, valortotal, valorunit2, valortotal2, valorcompra;

		codpeca = sc.nextInt();
		numpeca = sc.nextInt();
		valorunit = sc.nextDouble();
		valortotal = numpeca * valorunit;
		codpeca1 = sc.nextInt();
		numpeca2 = sc.nextInt();
		valorunit2 = sc.nextDouble();
		valortotal2 = numpeca2 * valorunit2;
		valorcompra = valortotal + valortotal2;
		
		
		System.out.printf("Valor a pagar: %.2f%n", valorcompra);
		
		sc.close();

	}

}
