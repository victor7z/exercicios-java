package m03_poo_associacao.teste;

import m03_poo_associacao.dominio.VideoGame;

public class VideoGameTeste {
    static void main(String[] args) {
        VideoGame.exibirCatalogo();
        VideoGame videoGame01 = new VideoGame("playone");
        VideoGame videoGame02 = new VideoGame("playtwo");
        
        videoGame01.exibirJogador();
        videoGame02.exibirJogador();


    }
}
