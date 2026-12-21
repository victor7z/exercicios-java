package m12_excecoes01.teste;

public class Contagem {
    static void main(String[] args) {
        contar(10);
    }
    public static void contar(int numero){
        System.out.println(numero);
        contar(numero - 1);
    }

}
