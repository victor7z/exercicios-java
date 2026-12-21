package m08_poo_abstratas.dominio;

public class CaixaFragil extends Caixa{


    public CaixaFragil(String descricao, double peso) {
        super(descricao, peso);
    }

    @Override
    public double calcularFrete() {
        double freteCaixa = super.calcularFrete();
        return freteCaixa + freteCaixa * 0.5;
    }
}
