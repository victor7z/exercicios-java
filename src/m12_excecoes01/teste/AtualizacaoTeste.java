package m12_excecoes01.teste;

import java.io.IOException;

public class AtualizacaoTeste {
    static void main(String[] args) {
        try {
            baixarAtualizacao(true);
            baixarAtualizacao(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Fim do programa");


    }

    private static void baixarAtualizacao(boolean temInternet) throws IOException{
        if(temInternet == false) {
            throw new IOException("Sem conexão com a internet");
        }
        else {
            System.out.println("Download concluido");
        }

    }
}
