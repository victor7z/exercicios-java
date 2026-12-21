package m12_excecoes01.teste;

import java.io.File;
import java.io.IOException;

public class ExceptionTeste01 {
    static void main(String[] args) {
        try {
        File arquivo = new File("arquivo/teste.txt");
            arquivo.createNewFile();
            System.out.println("Arquivo criado");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
