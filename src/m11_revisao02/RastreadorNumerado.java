package m11_revisao02;

public class RastreadorNumerado implements Rastreador{
    private int contador = 1;

    @Override
    public void registrar(String mensagem) {
        System.out.println("[" + (contador++) + "] " +mensagem);
    }
}
