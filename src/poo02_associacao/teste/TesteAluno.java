package poo02_associacao.teste;

import poo02_associacao.dominio.Aluno;
import poo02_associacao.dominio.Sala;

public class TesteAluno {
    static void main(String[] args) {
        Aluno aluno1 = new Aluno("José");
        Sala sala = new Sala(1);
        
        aluno1.setSala(sala);

        aluno1.imprimir();
    }
}
