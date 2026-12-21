package m08_poo_abstratas.dominio;

public class ServicoPostal {

    public static void processar(Encomenda encomenda){
        System.out.println("Encomenda: "+ encomenda.getDescricao());
        if (encomenda.getPeso() > 0){
            System.out.println("Frete: R$ "+ encomenda.calcularFrete());
        }else {
            System.out.println("Encomenda inválida: peso deve ser maior que zero.");
        }
        System.out.println("-------------------------");
    }
}
