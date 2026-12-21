package m03_poo_associacao.teste;

import m03_poo_associacao.dominio.Jogador;
import m03_poo_associacao.dominio.Time;

public class JogadorTeste {
    static void main(String[] args) {
        Jogador jogador01 = new Jogador("Neymar");
        Time time = new Time("Seleção Brasileira");
        jogador01.setTime(time);

        jogador01.imprimir();
    }
}
