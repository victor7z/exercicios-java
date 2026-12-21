package m04_poo_heranca.teste;

import m04_poo_heranca.dominio.Aluno;
import m04_poo_heranca.dominio.Local;
import m04_poo_heranca.dominio.Professor;
import m04_poo_heranca.dominio.Seminario;

public class SistemaSeminarioTeste {
    static void main(String[] args) {
        Local local1 = new Local("rua de exemplo 123");
        Professor professor1 = new Professor("Alberto", "Filosofia");
        Aluno aluno1 = new Aluno("Victor", 19);
        Aluno[] alunosSeminario = new Aluno[]{aluno1};

        Seminario seminario1 = new Seminario("A historia do Java", local1,alunosSeminario);

        Seminario[] seminariosDiponiveis = new Seminario[]{seminario1};
        professor1.setSeminarios(seminariosDiponiveis);


        professor1.imprime();
    }
}
