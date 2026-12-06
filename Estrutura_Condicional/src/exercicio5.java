import java.util.Locale;
import java.util.Scanner;

public class exercicio5 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite a nota do primeiro bimeste:");
		double a = sc.nextDouble();
		System.out.println("Digite a nota do segundo bimeste:");
		double b = sc.nextDouble();
		System.out.println("Digite a nota do terceiro bimeste:");
		double c = sc.nextDouble();
		System.out.println("Digite a nota do quarto bimeste:");
		double d = sc.nextDouble();

		double media = (a * 2 + b * 3 + c * 4 + d * 1) / 10.0;

		if (media >= 7.0) {
			System.out.printf("Média: %.1f.%nAluno Aprovado", media);
		} else if (media < 5.0) {
			System.out.printf("Média: %.1f.%nAluno Reprovado", media);
		} else {
			System.out.println("Média: " + media + "  Aluno em Exame.");
		}
		sc.close();

	}

}
