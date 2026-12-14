package revisaoGeral01.dominio.reforco;

public class Professor {

    public void darBonus(int nota){
        nota = nota + 2;
    }

    public void trocarNome(Aluno aluno){
        aluno.setnome("Aluno sem nome");
    }
}
