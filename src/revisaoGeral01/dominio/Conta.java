package revisaoGeral01.dominio;

public abstract class Conta {
    protected String titular;
    protected double saldo;

    public Conta(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public abstract double calcularTarifa();

    public void imprime(){
        System.out.println("===  Conta Bancaria  ===");
        System.out.println("Titular: " + this.titular);
        System.out.println("Saldo: " + this.saldo);
        System.out.println("Tarifa: " + calcularTarifa());
        System.out.println();
    }
}
