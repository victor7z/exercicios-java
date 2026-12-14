package revisaoGeral01.dominio.reforco;

public class Aluno {
    private String nome;
    private int notas[];

    public Aluno(String nome, int[] notas) {
        this.nome = nome;
        this.notas = notas;
    }

    public String getNome(){
        return this.nome;
    }
    public void setnome(String nome){
        this.nome = nome;
    }

    public double calcularMedia(){
        if(notas != null){
            double soma = 0;
            for (int nota : notas){
                soma += nota;
            }
            return soma / notas.length;
        }
        return 0;
    }

    public boolean estaAprovado(){
        return calcularMedia() >= 7;
    }
}
