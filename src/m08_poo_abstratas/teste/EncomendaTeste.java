package m08_poo_abstratas.teste;

import m08_poo_abstratas.dominio.*;

public class EncomendaTeste {
    static void main(String[] args) {
        Carta carta = new Carta("Contrato", 0.1);
        Caixa caixa = new Caixa("Livros", 3);
        CaixaFragil caixaFragil = new CaixaFragil("Vaso", 2);
        Caixa caixa2 = new Caixa("Teste", -1);

        ServicoPostal.processar(carta);
        ServicoPostal.processar(caixa);
        ServicoPostal.processar(caixaFragil);
        ServicoPostal.processar(caixa2);
    }
}
