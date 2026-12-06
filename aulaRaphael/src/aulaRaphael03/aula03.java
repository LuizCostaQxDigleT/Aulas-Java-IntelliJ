package aulaRaphael03;

class aula03 {
	/*
	 * Acesso defalt (package-private):
	 * visível apenas para classes do mesmo pacote
	 */
	int defaultAtributo = 1;
	
	/*
	 * Acesso protected:
	 * visivel para classes do mesmo pacote e subclasses
	 */
	
	protected int protectedAtributo = 2;
	
	// Acesso public: visível para todas as classes
	
	public int publicAtributo = 3;
	
	// Acesso private: vispivel apenas dentro desta classe
	private int privateAtributo = 4;
	
	// Método com acesso default
	void defaultMetodo() {
		System.out.println("Método default");
	}
	// Método com acesso protected
	protected void protectedMetodo() {
		System.out.println("Método protected");
	}
	// Método com acesso public
	public void publicMetodo() {
		System.out.println("Métoto public: " + this.privateAtributo);
	}
	// Método com acesso private
	private void privateMetodo() {
		System.out.println("Método private");
	}
	// Método publico que permite chamar o método private internamente
	public void chamarPrivate() {
		privateMetodo();
	}
	
}