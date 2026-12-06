package entities;

public class Produto {

	private final String nome;
	private final double preco;
	private int quantidade;

	
    public Produto(String nome, double preco, int quantidade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        if (preco <= 0 || !Double.isFinite(preco)) {
            throw new IllegalArgumentException("O preço deve ser positivo.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void repor(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("A reposição deve ser positiva.");
        }
        quantidade += unidades;
    }

    public boolean vender(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("A venda deve ser positiva.");
        }
        if (unidades > quantidade) {
            return false;
        }
        quantidade -= unidades;
        return true;
    }

    public double calcularValorEstoque() {
        return preco * quantidade;
    }
}
