package m11_revisao02;

public class RastreadorConsole implements Rastreador{

    @Override
    public void registrar(String mensagem) {
        System.out.println("[LOG] " + mensagem);
    }
}
