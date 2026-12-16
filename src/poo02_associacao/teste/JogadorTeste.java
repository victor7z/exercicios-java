package poo02_associacao.teste;

import poo02_associacao.dominio.Jogador;
import poo02_associacao.dominio.Time;

public class JogadorTeste {
    static void main(String[] args) {
        Jogador jogador01 = new Jogador("Neymar");
        Time time = new Time("Seleção Brasileira");
        jogador01.setTime(time);

        jogador01.imprimir();
    }
}
