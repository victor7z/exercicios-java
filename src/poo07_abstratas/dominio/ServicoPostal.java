package poo07_abstratas.dominio;

public class ServicoPostal {

    public static void processar(Encomenda encomenda){
        System.out.println("Encomenda: "+ encomenda.descricao);
        System.out.println("Frete: "+ encomenda.calcularFrete());
        System.out.println("-------------------------");
    }
}
