package revisaoGeral01.Desafio.dominio;

public class Jogo extends Produto{
    private Plataforma plataforma;
    private int classificacao;

    public Jogo(String nome, double preco, Plataforma plataforma, int classificacao){
        super(nome, preco);
        this.classificacao = classificacao;
        this.plataforma = plataforma;
    }

    @Override
    public double calcularPrecoFinal() {
        return preco + plataforma.calcularTaxa(preco);
    }

    @Override
    public String toString() {
        return super.toString() + " | Final: R$ " + calcularPrecoFinal();
    }

    public int getClassificacao(){
        return this.classificacao;
    }
}
