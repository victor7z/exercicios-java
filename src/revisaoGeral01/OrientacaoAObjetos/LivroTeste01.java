package revisaoGeral01.OrientacaoAObjetos;

import revisaoGeral01.dominio.Biblioteca;
import revisaoGeral01.dominio.Livro;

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
