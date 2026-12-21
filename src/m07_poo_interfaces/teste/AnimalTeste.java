package m07_poo_interfaces.teste;

import m07_poo_interfaces.dominio.Cachorro;
import m07_poo_interfaces.dominio.Gato;

public class AnimalTeste {
    static void main(String[] args) {
        Cachorro cachorro = new Cachorro("rex");
        Gato gato = new Gato("Mia");


        System.out.println("==============");
        cachorro.apresentar();
        System.out.println("==============");
        gato.apresentar();

    }
}
