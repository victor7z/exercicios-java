package revisaoGeral01.dominio;

public class Moto extends Veiculo{
    private int cilindradas;

    public Moto(String marca, int ano, int cilindradas){
        super(marca, ano);
        this.cilindradas = cilindradas;
    }

    public void imprime(){
        super.imprime();
        System.out.println("Cilindradas: "+ this.cilindradas);
    }
}
