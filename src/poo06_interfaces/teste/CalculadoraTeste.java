package poo06_interfaces.teste;

import poo06_interfaces.dominio.Calculadora;
import poo06_interfaces.dominio.Imposto;

public class CalculadoraTeste {
    static void main(String[] args) {
        Calculadora.mostrarTaxa();
        System.out.println(Calculadora.TAXA);
        Imposto imposto = new Imposto();
        System.out.println(imposto.calcularValor(200));
    }
}
