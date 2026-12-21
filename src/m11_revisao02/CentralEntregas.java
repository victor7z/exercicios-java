package m11_revisao02;

public class CentralEntregas {
    private Rastreador rastreador;

    public CentralEntregas(Rastreador rastreador){
        this.rastreador = rastreador;
    }


    public void despachar(Entrega entrega){
        rastreador.registrar("Despachando " + entrega.toString());
        if (entrega instanceof EntregaRefrigerada){
            EntregaRefrigerada entregaRefrigerada = ((EntregaRefrigerada) entrega);
            entregaRefrigerada.verificarTemperatura();
        }
        rastreador.registrar("Total da entrega " + entrega.getCodigo() + ": R$ " + entrega.calcularTotal());

    }

}
