package revisaoGeral01.OrientacaoAObjetos;

import revisaoGeral01.dominio.Conta;
import revisaoGeral01.dominio.ContaCorrente;
import revisaoGeral01.dominio.ContaInvestimento;
import revisaoGeral01.dominio.ContaPoupanca;

public class ContasTeste {
    static void main(String[] args) {
        Conta conta01 = new ContaCorrente("Ana", 1000);
        Conta conta02 = new ContaPoupanca("Carlos", 500);
        Conta conta03 = new ContaInvestimento("Bruna", 2000);
        /* Fazer new Conta x ou new ContaEspecial da erro pois sao classes abstratas ou seja sao usadas apenas como "Modelo"*/

        conta01.imprime();
        conta02.imprime();
        conta03.imprime();
    }
}
