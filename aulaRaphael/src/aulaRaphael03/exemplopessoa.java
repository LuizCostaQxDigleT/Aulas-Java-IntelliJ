package aulaRaphael03;

public class exemplopessoa {
	public static void main (String[] args) {
		Pessoa p1 = new Pessoa("Amanda", 35);
		System.out.println(p1.toString());
		Pessoa pessoa = new Pessoa();
		pessoa.setNome("Luiz Paulo");
		pessoa.setIdade(38);
		
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Idade: " + pessoa.getIdade());
		
		
	}

}
