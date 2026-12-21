package m09_revisao01.teste;

import m09_revisao01.dominio.Jogador;
import m09_revisao01.dominio.Treinador;

public class Jogador1Teste {
    static void main(String[] args) {
        Jogador jogador1 = new Jogador();
        Treinador treinador1 = new Treinador();
        jogador1.nome= "Ronaldo";
        jogador1.posicao = "Atacante";
        jogador1.golsPorJogo = new int[]{2,4,5,4};

        jogador1.imprime();
        System.out.println(jogador1.mediaGols());
        treinador1.zerarNome(jogador1);
        System.out.println(jogador1.nome);
    }
}
