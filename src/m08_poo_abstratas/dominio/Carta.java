package m08_poo_abstratas.dominio;

public class Carta extends Encomenda{

    public Carta(String descricao, double peso) {
        super(descricao, peso);
    }

    @Override
    public double calcularFrete(){
        return 5.00;
    }

}
