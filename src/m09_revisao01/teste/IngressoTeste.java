package m09_revisao01.teste;

import m09_revisao01.dominio.Ingresso;
import m09_revisao01.dominio.TipoIngresso;

public class IngressoTeste {
    static void main(String[] args) {
        Ingresso ingresso01 = new Ingresso("Alvin e os Esquilos", TipoIngresso.MEIA);
        System.out.println(ingresso01);

        System.out.println(TipoIngresso.MEIA.calcularPreco(300));
        System.out.println(TipoIngresso.buscarCodigo(1));

    }
}
