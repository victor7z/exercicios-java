package revisaoGeral01.dominio;

public class ContaPoupanca extends Conta{

    public ContaPoupanca(String titular, double saldo){
        super(titular, saldo);
    }

    @Override
    public double calcularTarifa() {
        return 0;
    }
}
