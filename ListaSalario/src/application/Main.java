package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.ListaSalario;

public class Main {
	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		List<ListaSalario> list = new ArrayList<>();

		System.out.print("Quantos colaboradores deseja registrar? ");
		int n = sc.nextInt();

		for (int i = 0; i <= n; i++) {
			System.out.println();
			System.out.println("Colaborador #" + (i + 1) + ": ");

			System.out.print("Matrícula: ");
			int matricula = sc.nextInt();
			while (hasMatricula(list, matricula)) {
				System.out.print("Matrícula já está em uso. Tente novamente: ");
				matricula = sc.nextInt();
			}

			System.out.print("Nome: ");
			sc.nextLine();
			String nome = sc.nextLine();
			System.out.print("Salário: ");
			double salario = sc.nextDouble();
			list.add(new ListaSalario(matricula, nome, salario));
		}

		System.out.println();
		System.out.print("Insira a matrícula do funcionário que receberá o aumento salarial: ");
		int matricula = sc.nextInt();
		ListaSalario listasalario = list.stream().filter(x -> x.getMatricula() == matricula).findFirst().orElse(null);
		if (listasalario == null) {
			System.out.println("Esta matricula não existe!");
		} else {
			System.out.print("Entre com a porcentagem: ");
			double porcentagem = sc.nextDouble();
			listasalario.aumentodeSalario(porcentagem);
		}

		System.out.println();
		System.out.println("Lista de colaboradores:");
		for (ListaSalario obj : list) {
			System.out.println(obj);
		}

		sc.close();
	}

	public static boolean hasMatricula(List<ListaSalario> list, int matricula) {
		ListaSalario listaSalario = list.stream().filter(x -> x.getMatricula() == matricula).findFirst().orElse(null);
		return listaSalario != null;
	}

}