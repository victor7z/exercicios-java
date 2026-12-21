package m10_poo_polimorfismo.dominio;

public class Papagaio extends Animal {

    public Papagaio(String nome){
        super(nome);
    }

    @Override
    public String emitirSom(){
        return "Curupaco!";
    }
}
