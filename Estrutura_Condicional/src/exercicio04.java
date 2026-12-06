import java.util.Scanner;

public class exercicio04 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int hinic, hfinal, duracao;

		System.out.println("Digite a hora do começo do jogo:");
		hinic = sc.nextInt();
		System.out.println("Digite a hora final do jogo:");
		hfinal = sc.nextInt();

		if (hinic < hfinal) {
			duracao = hfinal - hinic;
		}
		else {
			duracao = 24 - hinic + hfinal;
		}
		
		System.out.println("O Jogo durou "+ duracao +" hora(s)");


		sc.close();

	}

}
