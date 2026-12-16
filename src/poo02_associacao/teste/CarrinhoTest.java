package poo02_associacao.teste;

import poo02_associacao.dominio.Carrinho;

public class CarrinhoTest {
    static void main(String[] args) {
        double[] precos = {10.0, 20.0, 30.0};

        Carrinho carrinho01 = new Carrinho(precos);
        carrinho01.exibirPrecos();
    }
}
