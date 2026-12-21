package m11_revisao02;

public class EntregaRefrigerada extends EntregaCarro{

    public EntregaRefrigerada(String codigo, double distancia, Prioridade prioridade){
        super(codigo, distancia, prioridade);
    }

    @Override
    public double calcularFrete() {
        return super.calcularFrete() + 15;
    }

    public void verificarTemperatura(){
        System.out.println("Temperatura da carga " + getCodigo() + " conferida");
    }

}
