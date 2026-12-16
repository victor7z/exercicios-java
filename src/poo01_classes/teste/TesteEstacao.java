package poo01_classes.teste;

import poo01_classes.dominio.EstacaoMeteorologica;

public class TesteEstacao {
    static void main(String[] args) {
        EstacaoMeteorologica cidade1 = new EstacaoMeteorologica();

        cidade1.definirCidade("São Paulo");


        cidade1.exibirRelatorio(20,25,30);
        cidade1.exibirRelatorio();
    }
}
