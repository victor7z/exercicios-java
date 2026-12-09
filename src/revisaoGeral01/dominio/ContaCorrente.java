package revisaoGeral01.dominio;

public class ContaCorrente extends Conta{

    public ContaCorrente(String titular, double saldo){
        super(titular, saldo);
    }

    @Override
    public double calcularTarifa() {
        return 12.5;
    }
}
