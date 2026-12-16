package poo06_interfaces.teste;

import poo06_interfaces.dominio.Emails;
import poo06_interfaces.dominio.Notificador;
import poo06_interfaces.dominio.Sms;

public class NotificadorTeste {
    static void main(String[] args) {
        Emails email = new Emails();
        Sms sms = new Sms();
        email.enviar("pedido enviado");
        sms.enviar("pedido enviado");
    }
}
