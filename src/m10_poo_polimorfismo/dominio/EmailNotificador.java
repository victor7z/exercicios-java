package m10_poo_polimorfismo.dominio;

import m10_poo_polimorfismo.dominio.Repositorio.Notificador;

public class EmailNotificador implements Notificador{

    @Override
    public void enviar(String destinatario, String mensagem){
        System.out.println("[EMAIL] Para " + destinatario + ": " + mensagem);
    }
}
