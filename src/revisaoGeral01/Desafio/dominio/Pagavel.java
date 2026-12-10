package revisaoGeral01.Desafio.dominio;

public interface Pagavel {
    double DESCONTO_MAXIMO = 0.20;


    double calcularTotal();

    static  boolean descontoPermitido(double percentual){
        if (percentual > 0 && percentual <= DESCONTO_MAXIMO){
            return true;
        }
        return false;
    }


}
