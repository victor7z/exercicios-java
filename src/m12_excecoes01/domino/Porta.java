package m12_excecoes01.domino;

import java.io.Closeable;
import java.io.IOException;

public class Porta implements Closeable {
    private String nome;

    public Porta(String nome){
        this.nome = nome;
        System.out.println("Abrindo a porta: " + this.nome);
    }


    @Override
    public void close() throws IOException {
        System.out.println("Fechando a porta: " + this.nome);
    }
}
