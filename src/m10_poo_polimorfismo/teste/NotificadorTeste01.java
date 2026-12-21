package m10_poo_polimorfismo.teste;

import m10_poo_polimorfismo.dominio.EmailNotificador;
import m10_poo_polimorfismo.dominio.PedidoService;
import m10_poo_polimorfismo.dominio.PushNotificador;
import m10_poo_polimorfismo.dominio.Repositorio.Notificador;
import m10_poo_polimorfismo.dominio.SmsNotificador;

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
