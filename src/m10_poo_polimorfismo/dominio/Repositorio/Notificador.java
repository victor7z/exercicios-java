package m10_poo_polimorfismo.dominio.Repositorio;

public interface Notificador {
    public abstract void enviar(String destinatario, String mensagem);
}
