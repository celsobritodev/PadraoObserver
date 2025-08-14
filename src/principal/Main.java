package principal;



import java.util.Arrays;
import java.util.List;

import model.Email;
import model.Pedido;
import model.WhatsApp;
import observer.Observer;
import observer.StatusPedido;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		
		Email email = new Email();
		WhatsApp whatsapp = new WhatsApp();
		
		List<Observer> observadores = Arrays.asList(email, whatsapp);
		
		Pedido pedido = new Pedido(observadores);
		
		
		pedido.mudancaStatus(StatusPedido.PENDENTE_PAGAMENTO);
		
		Thread.sleep(2000);
		
		pedido.mudancaStatus(StatusPedido.PAGAMENTO_APROVADO);
		
		Thread.sleep(2500);
		
		pedido.mudancaStatus(StatusPedido.EM_TRANSPORTE);
		
		Thread.sleep(3500);
		
		pedido.mudancaStatus(StatusPedido.ENTREGUE);
		

	}

}
