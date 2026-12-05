package revisaoGeral01.OrientacaoAObjetos;

public class Jogador {
    public String nome;
    public String posicao;
    public int[] golsPorJogo;

    public void imprime(){
        System.out.println(this.nome);
        System.out.println(this.posicao);
        if (golsPorJogo != null){
            for (int gols : golsPorJogo){
                System.out.println("Gols: "+gols);
            }
        }else{
            System.out.println("O jogador não marcou gols na Temporada!");
        }
    }

    public double mediaGols() {
        if (golsPorJogo == null) {
            return 0;
        }
        int soma = 0;
        for (int gols : golsPorJogo) {
            soma += gols;
        }
        return (double) soma / golsPorJogo.length;
    }


}
