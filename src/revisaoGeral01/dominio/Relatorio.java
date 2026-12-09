package revisaoGeral01.dominio;

public class Relatorio implements Imprimivel, Exportavel{
    private String titulo;

    public Relatorio(String titulo){
        this.titulo = titulo;
    }

    @Override
    public void imprimir() {
        System.out.println("Imprimindo Relatorio: " + this.titulo);
    }

    @Override
    public void exportar(){
        System.out.println("Exportando relatório: "+ this.titulo);
    }
}
