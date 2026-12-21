package m07_poo_interfaces.dominio;

public class ImpressoraSimples implements Imprimivel{

    @Override
    public void imprimir(String documento) {
        System.out.println("Impressora simples imprimindo: " + documento);
    }
}
