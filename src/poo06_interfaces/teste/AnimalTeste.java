package poo06_interfaces.teste;

import poo06_interfaces.dominio.Cachorro;
import poo06_interfaces.dominio.Gato;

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
