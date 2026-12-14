package revisaoGeral01.dominio.reforco;

public class AlunoTeste {
    static void main(String[] args) {
        Aluno aluno01 = new Aluno( "Victor", new int[]{7,8,6,8});
        double media = aluno01.calcularMedia();
        System.out.println(media);
        System.out.println(aluno01.estaAprovado());
        int nota = 5;
        Professor professor = new Professor();
        professor.darBonus(nota);
        System.out.println(nota);
        professor.trocarNome(aluno01);
        System.out.println(aluno01.getNome());
    }
}
