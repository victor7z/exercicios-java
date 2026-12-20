package poo08_polimorfismo.dominio;

import poo08_polimorfismo.dominio.Repositorio.Notificador;

public class SmsNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensagem){
        System.out.println("[SMS] Para " + destinatario + ": " + mensagem);
    }
}
