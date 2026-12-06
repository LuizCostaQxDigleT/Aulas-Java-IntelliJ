package java_poo;

public class PagamentoValePresente implements FormaPagamento {
	@Override
	public void pagar(double valor) {
		System.out.printf("Utilizzando R$ %.2f do vale-presente.%n", valor);
	}

}
