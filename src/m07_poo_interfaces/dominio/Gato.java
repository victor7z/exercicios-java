package m07_poo_interfaces.dominio;

public class Gato extends Animal{
    public Gato(String nome) {
        super(nome);
    }

    @Override
    public void emitirSom() {
        System.out.println("miau!");
    }

}
