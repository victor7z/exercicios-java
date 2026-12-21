package m10_poo_polimorfismo.dominio;

public class Cachorro extends Animal{

    public Cachorro(String nome){
        super(nome);
    }

    @Override
    public String emitirSom(){
        return "Au au";
    }

    public void passear(){
        System.out.println(getNome() + " foi passear no parque");
    }
}
