package poo07_abstratas.dominio;

public abstract class Encomenda {
    protected String descricao;
    protected double peso;

    public Encomenda(String descricao, double peso){
        this.descricao = descricao;
        this.peso = peso;
    }

    public abstract double calcularFrete();
}
