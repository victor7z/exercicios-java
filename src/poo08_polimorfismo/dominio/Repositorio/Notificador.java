package poo08_polimorfismo.dominio.Repositorio;

public interface Notificador {
    public abstract void enviar(String destinatario, String mensagem);
}
