package revisaoGeral01.dominio;

public class Veiculo {
    protected String marca;
    protected int ano;

    static {
        System.out.println("Bloco estatico do Veiculo"); /*1*/
    }

    {
        System.out.println("Bloco de inicialização do Veiculo");/*3*/
    }

    public Veiculo(String marca, int ano){
        this.marca = marca;
        this.ano = ano;
        System.out.println("Construtor do Veiculo");/*4*/
    }

    public void imprime(){
        System.out.println("Marca: " + this.marca);
        System.out.println("Ano: " + this.ano);
    }

}
