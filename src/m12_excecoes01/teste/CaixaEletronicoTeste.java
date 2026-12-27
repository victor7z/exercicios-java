package m12_excecoes01.teste;

public class CaixaEletronicoTeste {
    static void main(String[] args) {
        sacar(100);
        sacar(800);

    }
    private static void sacar(double valor){
        try {
            System.out.println("Cartão Inserido");
            if (valor > 500){
                throw new IllegalArgumentException("Saldo Insuficiente");
            }
            System.out.println("Saque de: "+ valor);
        }
        catch (IllegalArgumentException e){
            e.printStackTrace();
        }
        finally {
            System.out.println("Cartão devolvido");
        }
    }
}
