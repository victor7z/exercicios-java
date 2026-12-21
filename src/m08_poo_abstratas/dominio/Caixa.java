package m08_poo_abstratas.dominio;

public class Caixa extends Encomenda{


    public Caixa(String descricao, double peso) {
        super(descricao, peso);
    }

    @Override
    public double calcularFrete(){
        return 10 + (2 * getPeso());
    }

}
