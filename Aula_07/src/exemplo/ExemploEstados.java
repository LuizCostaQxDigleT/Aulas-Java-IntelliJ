package exemplo;

import enviar_emails.MinhaTarefa;

public class ExemploEstados {
	public static void main(String[] args) throws InterrupedException {
		Thread thread = new Thread(new MinhaTarefa(), "worker");

		System.out.println(thread.getState()); // NEW
		thread.start();

		Thread.sleep(100); // DA TEMPO PARA ENTRAR EM SLEEP()
		System.out.println(thread.getState()); // TIMED_WAITING

		thread.join();
		System.out.println(thread.getState()); // TERMINATED
	}

}
