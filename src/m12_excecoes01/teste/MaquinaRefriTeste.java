package m12_excecoes01.teste;

public class MaquinaRefriTeste {
    static void main(String[] args) {
        comprar(1,5);
        comprar(1,2);
        comprar(9,5);

    }
    private static void comprar(int botao, int dinheiro){
        try {
            String[] bebidas = {"Cola","Guaraná","Uva"};
            if (dinheiro < 5){
                throw new IllegalArgumentException("Dinheiro Insuficiente");
            }
            System.out.println("Saiu: " + bebidas[botao]);
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) { // No primeiro catch, acrescente | IndexOutOfBoundsException e leia o erro que a IDE marca.
            System.out.println("Dinheiro Devolvido");                          // o ERRO ocorre porque ArrayIndexOutOfBoundsException é extends de IndexOutOfBoundsException ou seja eu tenhno que escolher se capturo minha excessao mais generica ou nao o mesmo aconteceria se eu colocasse runtime
        } catch (RuntimeException e) {
            System.out.println("Maquina com defeito");
        }
    }
}
