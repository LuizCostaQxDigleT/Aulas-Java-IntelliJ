package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Aluno;

public class Program {

	public static void main (String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Aluno aluno = new Aluno();

		System.out.print("Digite o nome do Aluno: ");
		aluno.name = sc.nextLine();
		System.out.println();

		System.out.print("Digite a nota do primeiro trimestre: ");
		aluno.grade1 = sc.nextDouble();
		System.out.println();

		System.out.print("Digite a nota do segundo trimestre: ");
		aluno.grade2 = sc.nextDouble();
		System.out.println();

		System.out.print("Digite a nota do terceiro trimestre: ");
		aluno.grade3 = sc.nextDouble();
		System.out.println();

		System.out.printf("NOTA FINAL = %.2f pontos%n", aluno.finalGrade());

		if (aluno.finalGrade() < 60.0) {
			System.out.println("REPROVADO");
			System.out.printf("FALTOU %.2f PONTOS%n", aluno.missingPoints());
		} else {
			System.out.println("APROVADO");
		}

		sc.close();
	}

}
