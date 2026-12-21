package m11_revisao02;

public class EntregaMoto extends Entrega{

    public EntregaMoto(String codigo, double distancia, Prioridade prioridade){
        super(codigo, distancia, prioridade);
    }

    @Override
    public double calcularFrete() {
        return getDistancia() * 2;
    }
}
