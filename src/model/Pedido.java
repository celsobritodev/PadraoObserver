package model;

import java.util.List;

import observer.Observer;
import observer.StatusPedido;

public class Pedido {
	
	private final List<Observer> observadores;
	
	public Pedido(List<Observer> observadores) {
		this.observadores = observadores;
	}
	
	
	
	private void notificaObservadores(StatusPedido status) {
		observadores.forEach(observer -> observer.notificar(status));
	}
	
	public void mudancaStatus(StatusPedido status) {
		System.out.println("Mudança de status do pedido: " + status);
		notificaObservadores(status);
	
	}

}
