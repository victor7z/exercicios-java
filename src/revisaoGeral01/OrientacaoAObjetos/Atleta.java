package revisaoGeral01.OrientacaoAObjetos;

public class Atleta {
    private String nome;
    private Clube clube;

    public void imprime(){
        System.out.println("Atleta: "+ this.nome);
        if (getClube() != null){
            System.out.println("Clube: "+ getClube().getNome());
        }
        else {
            System.out.println("Nenhum clube cadastrado! ");
        }
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return this.nome;
    }

    public void setClube(Clube clube) {
        this.clube = clube;
    }
    public Clube getClube(){
        return this.clube;
    }
}
