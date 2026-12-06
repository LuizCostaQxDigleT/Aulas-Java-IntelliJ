package aulaRaphael03;

public class Exemplo {
	public static void main (String[] args) {
		aula03 obj = new aula03();
		// Acessando atributos
		System.out.println("Atributo defalt: " + obj.defaultAtributo);
		System.out.println("Atributo protected: " + obj.protectedAtributo);
		System.out.println("Atributo public: " + obj.publicAtributo);
		// A linha abaixo geraria erro, pois privateAtributo não é acessível fora da classe
		//System.out.println("Atributo private: " + obj.privateAtributo);
		// Chamando métodos
		obj.defaultMetodo();
		obj.protectedMetodo();
		obj.publicMetodo();
		// A linha abaixo geraria erro, pos privateMetodo não é acessivel fora da classe
		// obj.privateMetodo();
		obj.chamarPrivate(); // Método que internamente chama o método private
		subclasse sub = new subclasse ();
		sub.acessarAtributos();
	}

}
