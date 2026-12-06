import java.util.Locale;
import java.util.Scanner;

public class dados_pessoas {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		int n, qtdhomem, qtdmulher;
		double menoraltura, maioraltura, alturafemMedia, alturafemtotal;
		
		System.out.print("Quantas pessoas serão medidas? ");
		n = sc.nextInt();
		
		double[] altura = new double[n];
		char[] genero = new char[n];
		
		for (int i = 0; i < n; i ++) {
			System.out.printf("Dados do %da pessoa:\n", i + 1);
			System.out.printf("Altura da %da pessoa:\n", i + 1);
			altura[i] = sc.nextDouble();
			System.out.printf("Genero do %da pessoa:\n", i + 1);
			genero[i] = sc.next().charAt(0);
		}
		
		menoraltura = altura[0];
		maioraltura = altura[0];
		
		for (int i = 0; i < n; i++) {
			if(altura[i] > maioraltura) {
				maioraltura = altura[i];
			}
			if (altura[i] < menoraltura) {
				menoraltura = altura[i];
			}
		}
		qtdhomem = 0;
		qtdmulher = 0;
		alturafemtotal = 0;
		
		for (int i = 0; i < n; i++) {
			if (genero[i] == 'M') {
				qtdhomem++;
			}
			else {
				qtdmulher++;
				alturafemtotal = alturafemtotal + altura[i];
			}
		}
		
		alturafemMedia = alturafemtotal / qtdmulher;
		
		System.out.printf("Menor altura = %.2f\n", menoraltura);
		System.out.printf("Maior altura = %.2f\n", maioraltura);
		System.out.printf("Media das alturas das mulheres = %.2f\n", alturafemMedia);
		System.out.printf("Número de homens = %d\n", qtdhomem);
		
		
		sc.close();
	}

}
