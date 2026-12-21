package m10_poo_polimorfismo.dominio;

public class Gato extends Animal{

    public Gato(String nome){
        super(nome);
    }

    @Override
    public String emitirSom(){
        return "Miau";
    }

    public void apararUnhas(){
        System.out.println("Unhas de " + getNome() + " aparadas");
    }
}
