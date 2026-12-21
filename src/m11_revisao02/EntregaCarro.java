package m11_revisao02;

public class EntregaCarro extends Entrega{

    public EntregaCarro(String codigo, double distancia, Prioridade prioridade){
        super(codigo, distancia, prioridade);
    }

    @Override
    public double calcularFrete() {
        return (getDistancia() * 3) + 5;
    }
}
