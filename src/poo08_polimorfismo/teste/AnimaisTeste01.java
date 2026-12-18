package poo08_polimorfismo.teste;

import poo08_polimorfismo.dominio.*;

public class AnimaisTeste01 {
    static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex");
        Gato gato = new Gato("Mimi");
        Filhote filhote = new Filhote("Bolinha");
        Papagaio papagaio = new Papagaio("Loro");
        ClinicaService clinicaService = new ClinicaService();

        Animal[] animals = new Animal[]{cachorro, gato, filhote, papagaio};

        for (Animal animal : animals){
            clinicaService.atender(animal);
        }
    }
}
