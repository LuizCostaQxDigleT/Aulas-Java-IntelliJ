import java.util.Scanner;

public class exercicio3 {

	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Digite o lado A:");
		int a = sc.nextInt();
		System.out.println("Digite o lado B:");
		int b = sc.nextInt();
		System.out.println("Digite o lado C:");
		int c = sc.nextInt();
		
		if ( a + b > c && a + c > b && b + c > a) {
			if ( a == b && b == c) {
				System.out.println("Equilátero.");
			}else if ( a == b || b == c || a == c) {
				System.out.println("Isosceles.");
			}else {
				System.out.println("Escaleno.");
			}
		}else {
			System.out.println("Não forma um triângulo.");
		}
			
			sc.close();
		}
		
		
	}
