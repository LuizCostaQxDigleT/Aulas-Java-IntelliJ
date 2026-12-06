import java.util.Scanner;

public class exercicio01 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Digite a senha de 4 dígitos:");
		int senha = sc.nextInt();
		
		while(senha != 2002) {
			System.out.println("Senha inválida.");
			System.out.println("Digite a senha de 4 digitos:");
			senha = sc.nextInt();
		}
		
		System.out.println("Acesso permitido.");
		sc.close();
	}

}
