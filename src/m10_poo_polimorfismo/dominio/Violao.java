package m10_poo_polimorfismo.dominio;

public class Violao extends Instrumento{

    public Violao(String nome){
        super(nome);
    }

    @Override
    public String tocar(){
        return "Dedilhando as cordas";
    }

    public void afinar(){
        System.out.println("Afinando " + getNome() + " em MI padrão");
    }
}
