package a_revisao01.teste;

import a_revisao01.dominio.Carregavel;
import a_revisao01.dominio.Smartphone;

public class SmartphoneTeste {
    static void main(String[] args) {
        Smartphone smartphone = new Smartphone(20);
        smartphone.carregar(50);
        smartphone.carregar(50);
        smartphone.conectavel("Casa_5G");
        System.out.println(Carregavel.nivelValido(150));

    }
}
