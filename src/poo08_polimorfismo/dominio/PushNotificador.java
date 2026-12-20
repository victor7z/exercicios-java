package poo08_polimorfismo.dominio;

import poo08_polimorfismo.dominio.Repositorio.Notificador;

public class PushNotificador implements Notificador{
    @Override
    public void enviar(String destinatario, String mensagem){
        System.out.println("[PUSH] Para " + destinatario + ": " + mensagem);
    }
}
