package revisaoGeral01.dominio;

public class ContaInvestimento extends ContaEspecial{

    public ContaInvestimento(String titular, double saldo){
        super(titular, saldo);
    }

    @Override
    public double calcularTarifa(){
        return saldo * 0.01;
    }

}
