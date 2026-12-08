package revisaoGeral01.dominio;

public class Carro extends Veiculo{
    private int portas;

    static {
        System.out.println("Bloco estatico do Carro");/*2*/
    }

    {
        System.out.println("Bloco de inicialização do Carro");/*5*/
    }

    public Carro(String marca, int ano, int portas){
        super(marca, ano);
        this.portas = portas;
        System.out.println("Construtor do Carro");/*6*/
    }

    public void imprime(){
        super.imprime();
        System.out.println("Portas: " + this.portas);
    }
}
