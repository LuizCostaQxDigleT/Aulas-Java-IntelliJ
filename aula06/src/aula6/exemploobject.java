package aula6;

public class exemploobject {
	
	public static void main(String[] args) {
		Object objeto = "Luiz";
		
		if (objeto instanceof String string) {
			System.out.println("O objeto é uma String: " + string);			
		} else {
			System.out.println("O objeto não é uma string");
		}		
	}
}
