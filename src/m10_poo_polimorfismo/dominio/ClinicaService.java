package m10_poo_polimorfismo.dominio;

public class ClinicaService {

    public void atender(Animal animal) {
        System.out.println("Atendendo " + animal.getNome() + ": " + animal.emitirSom());
        if (animal instanceof Filhote) {
            Filhote filhote = (Filhote) animal;
            filhote.passear();
            filhote.tomarMamadeira();

        } else if (animal instanceof Cachorro) {
            Cachorro cachorro = (Cachorro) animal;
            cachorro.passear();
        } else if (animal instanceof Gato) {
            Gato gato = (Gato) animal;
            gato.apararUnhas();
        }

    }
}

