package revisao01.teste;

import revisao01.dominio.Biblioteca;
import revisao01.dominio.Livro;

public class LivroTeste01 {
    static void main(String[] args) {
        Livro livro01 = new Livro("Dom Casmurro", "Machado de Assis", 1899);

        System.out.println(livro01);
        livro01.imprimirCapa();

        Biblioteca biblioteca01 = new Biblioteca();
        biblioteca01.livroDestaque.setTitulo("Memórias Póstumas");
        System.out.println(biblioteca01.livroDestaque.getTitulo());



    }
}
