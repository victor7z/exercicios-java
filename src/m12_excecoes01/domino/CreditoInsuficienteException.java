package m12_excecoes01.domino;

public class CreditoInsuficienteException extends Exception {

    public CreditoInsuficienteException(){
        super("Credito insuficiente");
    }

    public CreditoInsuficienteException(String mensagem){
        super(mensagem);
    }
}
