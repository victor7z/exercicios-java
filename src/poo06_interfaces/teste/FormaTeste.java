package poo06_interfaces.teste;

import poo06_interfaces.dominio.Circulo;
import poo06_interfaces.dominio.Quadrado;
import poo06_interfaces.dominio.Retangulo;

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
