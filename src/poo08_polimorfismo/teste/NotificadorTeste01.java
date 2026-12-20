package poo08_polimorfismo.teste;

import poo08_polimorfismo.dominio.EmailNotificador;
import poo08_polimorfismo.dominio.PedidoService;
import poo08_polimorfismo.dominio.PushNotificador;
import poo08_polimorfismo.dominio.Repositorio.Notificador;
import poo08_polimorfismo.dominio.SmsNotificador;

public class NotificadorTeste01 {
    static void main(String[] args) {
        Notificador notificador = new EmailNotificador();
        PedidoService pedidoService = new PedidoService(notificador);
        pedidoService.confirmarPedido("Ana",101);
        pedidoService.cancelarPedido("Ana",102);

        notificador = new SmsNotificador();
        pedidoService = new PedidoService(notificador);
        pedidoService.confirmarPedido("Bruno",103);

        notificador = new PushNotificador();
        pedidoService = new PedidoService(notificador);
        pedidoService.confirmarPedido("Carla",104);
    }
}
