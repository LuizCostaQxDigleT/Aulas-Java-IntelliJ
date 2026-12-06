import java.util.Scanner;

public class exercicio10 {
   
	public static void main(String[] args) {
        
		Scanner sc = new Scanner(System.in);
        
		System.out.println("Digite o valor a ser sacado:");
		int valor = sc.nextInt();
        int[] notas = {100, 50, 20, 10, 5};
        int[] qtd = new int[5];
        int resto = valor;
        for (int i = 0; i < notas.length; i++) {
            qtd[i] = resto / notas[i];
            resto = resto % notas[i];
        }
        if (resto != 0) {
            System.out.println("Valor invalido para saque");
        } else {
            for (int i = 0; i < notas.length; i++) {
                if (qtd[i] > 0) {
                    System.out.println(qtd[i] + " nota(s) de R$ " + notas[i]);
                }
            }
        }
        sc.close();
    }
}