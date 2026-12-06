
package entities;

public class Cadastro {

	private Integer id;
	private String produto;
	private Double preco;

	public Cadastro() {
	}

	public Cadastro(Integer id, String produto, Double preco) {
		this.id = id;
		this.produto = produto;
		this.preco = preco;
	}

	public int getId() {
		return id;
	}

	public void descontoProduto(double porcentagem) {
		preco -= preco * porcentagem / 100.0;
	}

	@Override
	public String toString() {
		return id + ", " + produto + ", " + String.format("%.2f", preco);
	}

}
