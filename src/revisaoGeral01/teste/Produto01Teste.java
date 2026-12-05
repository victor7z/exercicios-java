package revisaoGeral01.teste;

import revisaoGeral01.OrientacaoAObjetos.Produto;

public class Produto01Teste {
    static void main(String[] args) {
        Produto produto01 = new Produto("Mouse","Perifericos", 350,10);
        Produto produto02 = new Produto("Teclado", 340);
        produto01.imprime();
        produto02.imprime();
        produto01.setPreco(-10);
        System.out.println("===========");
        produto01.entrada(10);
        produto01.entrada(5,"DEVOLUÇÃO");
        System.out.println("Estoque atual: "+produto01.getEstoque());

    }
}
