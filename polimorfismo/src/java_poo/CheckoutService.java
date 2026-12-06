package java_poo;

public class CheckoutService {
	public void finalizarCompra(double valor, FormaPagamento formaPagamento) {
		System.out.println("Finalizar compra ...");
		formaPagamento.pagar(valor);
		System.out.println("Pedido criado com sucesso.");
	}

}
