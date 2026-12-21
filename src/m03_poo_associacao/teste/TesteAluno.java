package m03_poo_associacao.teste;

import m03_poo_associacao.dominio.Aluno;
import m03_poo_associacao.dominio.Sala;

public class TesteAluno {
    static void main(String[] args) {
        Aluno aluno1 = new Aluno("José");
        Sala sala = new Sala(1);
        
        aluno1.setSala(sala);

        aluno1.imprimir();
    }
}
