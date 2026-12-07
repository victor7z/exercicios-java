package revisaoGeral01.teste;

import revisaoGeral01.OrientacaoAObjetos.Pedido;

public class PedidoTeste01 {
    static void main(String[] args) {
        Pedido pedido01 = new Pedido();
        Pedido pedido02 = new Pedido();
        System.out.println("Total de pedidos: "+ Pedido.getTotalPedidos());
        Pedido.setTaxaEntrega(7.5);
        System.out.println("taxa de Entrega: "+ Pedido.getTaxaEntrega());
    }
}
