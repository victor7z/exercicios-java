package m07_poo_interfaces.dominio;

public class Sms implements Notificador{
    @Override
    public void enviar(String mensagem) {
        System.out.println("Sms: "+ mensagem);
    }
}
