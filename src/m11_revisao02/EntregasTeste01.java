package m11_revisao02;

public class EntregasTeste01 {
    static void main(String[] args) {
        EntregaMoto entregaMoto = new EntregaMoto("M01", 5, Prioridade.NORMAL);
        EntregaCarro entregaCarro = new EntregaCarro("C01",10, Prioridade.EXPRESSA);
        EntregaRefrigerada entregaRefrigerada = new EntregaRefrigerada("R01", 10 , Prioridade.NORMAL);

        Entrega[] entregas = new Entrega[]{entregaMoto, entregaCarro, entregaRefrigerada};

        RastreadorConsole rastreadorConsole = new RastreadorConsole();
        RastreadorNumerado rastreadorNumerado = new RastreadorNumerado();

        CentralEntregas centralEntregas = new CentralEntregas(rastreadorConsole);

        for (Entrega entrega : entregas){
            centralEntregas.despachar(entrega);
        }
        centralEntregas = new CentralEntregas(rastreadorNumerado);
        centralEntregas.despachar(entregaRefrigerada);
    }
}
