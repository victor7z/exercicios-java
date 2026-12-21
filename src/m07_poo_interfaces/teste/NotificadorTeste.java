package m07_poo_interfaces.teste;

import m07_poo_interfaces.dominio.Emails;
import m07_poo_interfaces.dominio.Notificador;
import m07_poo_interfaces.dominio.Sms;

public class NotificadorTeste {
    static void main(String[] args) {
        Emails email = new Emails();
        Sms sms = new Sms();
        email.enviar("pedido enviado");
        sms.enviar("pedido enviado");
    }
}
