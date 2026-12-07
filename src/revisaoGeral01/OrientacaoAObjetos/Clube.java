package revisaoGeral01.OrientacaoAObjetos;

public class Clube {
    private String nome;
    private Estadio estadio;
    private Atleta[] atletas;

    public void imprime(){
        System.out.print("Clube: "+ this.nome);
        System.out.println(" | Estadio: "+ estadio.getNome()+ " ("+ estadio.getCidade()+")");
        if (atletas != null){
            for (Atleta atleta : atletas){
            System.out.println("Atleta: "+ atleta.getNome());
            }
        }
        else {
            System.out.println("O time não tem atletas cadastrados");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Estadio getEstadio() {
        return estadio;
    }

    public void setEstadio(Estadio estadio) {
        this.estadio = estadio;
    }

    public Atleta[] getAtletas() {
        return atletas;
    }

    public void setAtletas(Atleta[] atletas) {
        this.atletas = atletas;
    }
}
