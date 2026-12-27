package m12_excecoes01.teste;

public class LanchoneteTeste {
    static void main(String[] args) {
        pedir(0,2);
        pedir(5,2);
        pedir(1,0);

    }

    private static void pedir(int item, int pessoas){
        try {
            String[] cardapio = {"X-burguer", "Batata", "Suco"};
            System.out.println("Pedido: " + cardapio[item]);

            System.out.println("Cada um paga: " + 30/ pessoas);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Esse item não existe");
        }
        catch (ArithmeticException e){
            System.out.println("Não da para dividir por zero pessoas");
        }
        catch (RuntimeException e) {  // esse RuntimeException tem que ficar por ultimo pois é a exception mais generica, se ele ficar em primeiro todas abaixo que extend ele sera desconsiderada e o código nem compila.
            System.out.println("Erro inesperado");
        }
    }
}
