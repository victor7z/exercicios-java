package poo08_polimorfismo.dominio;

import poo08_polimorfismo.dominio.Repositorio.Notificador;

public class PedidoService {
    private Notificador notificador;

    public PedidoService(Notificador notificador){
        this.notificador = notificador;
    }

    public void confirmarPedido(String cliente, int numeroPedido){
        notificador.enviar(cliente, "Pedido #" + numeroPedido + " confirmado");
    }

    public void cancelarPedido(String cliente, int numeroPedido){
        notificador.enviar(cliente,"Pedido #" + numeroPedido + " cancelado" );
    }
}
