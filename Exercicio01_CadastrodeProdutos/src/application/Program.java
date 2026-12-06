package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Cadastro;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		List<Cadastro> list = new ArrayList<>();

		System.out.print("Quentos produtos quer registrar ?");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println();
			System.out.println("Produto #" + i + ": ");

			System.out.print("ID: ");
			int id = sc.nextInt();
			while (hasId1(list, id)) {
				System.out.print("ID não existe!!!");
				id = sc.nextInt();
			}

			System.out.print("Nome: ");
			sc.nextLine();
			String nome = sc.nextLine();
			System.out.print("Preço: ");
			double preco = sc.nextDouble();
			list.add(new Cadastro(id, nome, preco));
		}

		System.out.println();
		System.out.print("Insira o ID do produto que receberá o desconto: ");
		int id = sc.nextInt();
		Cadastro cadastro = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
		if (cadastro == null) {
			System.out.println("Este produto não existe!");
		} else {
			System.out.print("Entre com a porcentagem: ");
			double porcentagem = sc.nextDouble();
			cadastro.descontoProduto(porcentagem);
		}
		System.out.println();
		System.out.println("Lista de produtos:");
		for (Cadastro obj : list) {
			System.out.println(obj);
		}

		sc.close();
	}

	private static boolean hasId1(List<Cadastro> list, int id) {
		for(Cadastro obj : list) {
			if (obj.getId()== id) {
				return true;
			}
		}
		return false;
	}
}
