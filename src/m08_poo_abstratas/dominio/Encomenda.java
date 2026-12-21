package m08_poo_abstratas.dominio;

public abstract class Encomenda {
    private String descricao;
    private double peso;

    public Encomenda(String descricao, double peso){
        this.descricao = descricao;
        this.peso = peso;
    }

    public abstract double calcularFrete();

    public String getDescricao(){
        return this.descricao;
    }

    public double getPeso(){
        return this.peso;
    }


}
