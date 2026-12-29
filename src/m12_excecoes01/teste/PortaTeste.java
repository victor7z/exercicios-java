package m12_excecoes01.teste;

import m12_excecoes01.domino.Porta;

import java.io.IOException;

public class PortaTeste {
    static void main(String[] args) {
        try(Porta porta = new Porta("Rua"); // esse try se chama try-with-resources ou try com recursos
            Porta porta2 = new Porta("Quarto")){
            System.out.println("Pegando o celular");
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
