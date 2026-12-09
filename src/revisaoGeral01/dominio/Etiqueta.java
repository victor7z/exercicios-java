package revisaoGeral01.dominio;

public class Etiqueta implements Imprimivel{
    private String texto;

    public Etiqueta(String texto) {
        this.texto = texto;
    }

    @Override
    public void imprimir() {
        System.out.println("Imprimindo etiqueta: " + this.texto);
    }
}
