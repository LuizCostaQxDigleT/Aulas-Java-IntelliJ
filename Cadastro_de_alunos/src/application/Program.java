package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Alunos;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		List<Alunos> list = new ArrayList<>();

		System.out.print("Quantos alunos? ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println();
			System.out.println("Aluno #" + i + ": ");

			System.out.print("Matrícula: ");
			int matricula = sc.nextInt();
			while (hasAlunos(list, matricula)) {
				System.out.print("Registro não existe.");
				matricula = sc.nextInt();
			}
			System.out.print("Nome: ");
			sc.nextLine();
			String nome = sc.nextLine();
			System.out.print("Nota: ");
			double nota = sc.nextDouble();
			list.add(new Alunos(matricula, nome, nota));
		}
		System.out.println();
		System.out.print("Digite a matricula do aluno que receberá pontos: ");
		double matBusca = sc.nextDouble();
		Alunos alunosEncontrado = list.stream().filter(x -> x.getMatricula() == matBusca).findFirst().orElse(null);
		if (alunosEncontrado == null) {
			System.out.println("Este registro não existe!!!");
		} else {
			System.out.print("Digite a nota (pontos) que quer adicionar: ");
			double pontosAdicionais = sc.nextDouble();
			alunosEncontrado.adicionarPontos(pontosAdicionais);
		}
		System.out.println();
		System.out.println("Lista de alunos: ");
		for (Alunos obj : list) {
			System.out.println(obj);
		}

		sc.close();

	}
	
	private static boolean hasAlunos (List<Alunos> list, int matricula) {
		for (Alunos obj : list) {
			if(obj.getMatricula() == matricula) {
				return true;
			}
		}
		return false;
	}

}
