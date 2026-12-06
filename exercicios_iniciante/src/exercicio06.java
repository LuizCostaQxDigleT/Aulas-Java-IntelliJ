import java.util.Locale;
import java.util.Scanner;

public class exercicio06 {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double A, B, C, areatriangulo, areacirculo, areatrapezio, areaquadrado, arearetangulo;

		A = sc.nextDouble();
		B = sc.nextDouble();
		C = sc.nextDouble();

		areatriangulo = (A * C) / 2;
		areacirculo = 3.14159 * (C * C);
		areatrapezio = (A + B) * C /2;
		areaquadrado = B * B;
		arearetangulo = A * B;
		
		System.out.printf("A área do triangulo é: %.3f%n", areatriangulo);
		System.out.printf("A área do circulo é: %.3f%n", areacirculo);
		System.out.printf("A área do trapézio é: %.3f%n", areatrapezio);
		System.out.printf("A área do quadrado é: %.3f%n", areaquadrado);
		System.out.printf("A área do retangulo é: %.3f%n", arearetangulo);
		
		sc.close();

	}

}
