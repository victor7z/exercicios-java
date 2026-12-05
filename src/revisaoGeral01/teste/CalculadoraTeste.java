package revisaoGeral01.teste;

import revisaoGeral01.OrientacaoAObjetos.Calculadora;

public class CalculadoraTeste {
    static void main(String[] args) {
        Calculadora calculadora01 = new Calculadora();
        int num = 5;

        calculadora01.somaDoisNumeros(20,20);
        calculadora01.multiplica(10,10);
        System.out.println(calculadora01.divide(10,5));
        System.out.println("num: "+ num + " antes do altera");
        calculadora01.alteraDoisNumero(num);
        System.out.println("num Depois do altera: "+num);
        calculadora01.somaVarios(40,40,10);

    }
}
