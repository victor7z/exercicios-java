package m12_excecoes01.teste;

import m12_excecoes01.domino.CreditoInsuficienteException;

public class LojaTeste01 {
    static void main(String[] args) {
        try {
            comprarArma(3000,2900);
            comprarArma(1500,2900);
        }
        catch (CreditoInsuficienteException e){
            e.printStackTrace();
        }
    }


    public static void comprarArma(int creditos, int preco) throws CreditoInsuficienteException {
        if (creditos < preco){
            throw new CreditoInsuficienteException("Faltam: " + (preco - creditos) + " Créditos");
        }
        System.out.println("Arma Comprada!");

    }
}
