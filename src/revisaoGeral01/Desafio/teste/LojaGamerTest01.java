package revisaoGeral01.Desafio.teste;

import revisaoGeral01.Desafio.dominio.*;

public class LojaGamerTest01 {
    static void main(String[] args) {
        Jogo fc = new Jogo("EA FC 26", 300, Plataforma.PLAYSTATION, 0);
        Jogo gta = new Jogo("GTA V", 150, Plataforma.XBOX, 18);
        Acessorio headset = new Acessorio("Headset", 250, 24);
        Acessorio controle = new Acessorio("Controle", 350, 12);
        Cliente cliente = new Cliente("Lucas", 2014);

        Carrinho carrinho = new Carrinho(cliente);
        cliente.setCarrinho(carrinho);

        carrinho.adicionar(fc);
        carrinho.adicionar(gta);                        // deve ser bloqueado pela idade
        carrinho.adicionarVarios(headset, controle);
        carrinho.aplicarDesconto(0.30);                 // deve ser recusado
        carrinho.aplicarDesconto(0.10);

    }
}
