package revisaoGeral01.dominio;

public class Ingresso {
    private String filme;
    private TipoIngresso tipo;

    public Ingresso(String filme, TipoIngresso tipo) {
        this.filme = filme;
        this.tipo = tipo;
    }

    public TipoIngresso getTipo() {
        return tipo;
    }

    @Override
    public String toString(){
        return "ingresso: " + " Filme: " + this.filme + ", Tipo: "+ this.tipo;
    }
}
