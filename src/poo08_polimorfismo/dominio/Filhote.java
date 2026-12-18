package poo08_polimorfismo.dominio;

public class Filhote extends Cachorro{

    public Filhote(String nome){
        super(nome);
    }

    @Override
    public String emitirSom(){
        return "Ain ain";
    }

    public void tomarMamadeira(){
        System.out.println(getNome() + " tomou a mamadeira");
    }
}
