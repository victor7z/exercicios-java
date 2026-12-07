package revisaoGeral01.OrientacaoAObjetos;

public class Pedido {
    private static int totalPedidos;
    private static double taxaEntrega;
    private int numero;

    static{
        System.out.println("Bloco static execultado");
        taxaEntrega = 5;
    }

    {
        System.out.println("Bloco de inicialização execultado");
    }

    public Pedido() {
        totalPedidos = 1;
        numero += totalPedidos;
        System.out.println("Pedido: "+ totalPedidos + " Criado");
    }

    public static int getTotalPedidos(){
        return totalPedidos;
    }
    public static void setTaxaEntrega(double taxaEntrega){
        Pedido.taxaEntrega = taxaEntrega;
    }
    public static double getTaxaEntrega(){
        return Pedido.taxaEntrega;
    }
}
