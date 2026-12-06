package entities;

public class CurrencyConverter {
	public static double dollarPrice;
	public static double dollar;
	public static double iof;
	public static double valor;
	
	public static double Reais() {
		valor = dollar * dollarPrice;
		iof = valor * 0.06;
		return valor + iof;
}
}
