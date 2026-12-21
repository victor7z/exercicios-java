package m10_poo_polimorfismo.teste;

import m10_poo_polimorfismo.dominio.Bateria;
import m10_poo_polimorfismo.dominio.Guitarra;
import m10_poo_polimorfismo.dominio.Instrumento;
import m10_poo_polimorfismo.dominio.Violao;

public class InstrumentosTeste01 {
    static void main(String[] args) {
        System.out.println("===== PARTE A =====");
        Instrumento instrumento = new  Violao("Violão Folk");
        instrumento.apresentar();
        instrumento  = new Bateria("Bateria Pearl");
        instrumento.apresentar();
        instrumento  = new Guitarra("Guitarra Strato");
        instrumento.apresentar();


        System.out.println("===== PARTE B =====");
        Violao violao01 = new Guitarra("Guitarra Strato");

        violao01.afinar();
        violao01.apresentar();

        System.out.println("===== VALIDAÇÃo =====");
        Violao violao02 = new Violao(null);
        violao02.apresentar();

    }
}
