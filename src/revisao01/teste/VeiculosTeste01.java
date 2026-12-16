package revisao01.teste;


import revisao01.dominio.Carro;
import revisao01.dominio.Moto;

public class VeiculosTeste01 {
    static void main(String[] args) {
        Carro carro01 = new Carro("Fiat", 2005, 4);
        Moto moto01 = new Moto("Yamaha", 2025,689);

        System.out.println("Moto");
        moto01.imprime();
        System.out.println("Carro");
        carro01.imprime();

    }
}
