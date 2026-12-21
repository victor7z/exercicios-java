package m07_poo_interfaces.teste;

import m07_poo_interfaces.dominio.Circulo;
import m07_poo_interfaces.dominio.Quadrado;
import m07_poo_interfaces.dominio.Retangulo;

public class FormaTeste {
    static void main(String[] args) {
        Quadrado quadrado = new Quadrado("quadrado", 4);
        Retangulo retangulo = new Retangulo("retangulo", 3, 5);
        Circulo circulo = new Circulo(2);

        quadrado.exibirArea();
        retangulo.exibirArea();
        circulo.exibirArea();
    }
}
