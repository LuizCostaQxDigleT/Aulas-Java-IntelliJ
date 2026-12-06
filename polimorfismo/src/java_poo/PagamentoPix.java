package java_poo;

public class PagamentoPix implements FormaPagamento {
	@Override
	public void pagar(double valor) {
		System.out.println("Gerando QR code PIX ...");
		System.out.printf("Pagamento PIX de R$ %.2f realizado.%n", valor);
	}

}
