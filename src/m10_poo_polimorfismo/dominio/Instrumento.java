package m10_poo_polimorfismo.dominio;


public abstract class Instrumento {
    private String nome;

    public Instrumento(String nome){
        if ( nome == null){
            this.nome = "Sem nome";
        }
        else this.nome = nome;
    }


    public abstract String tocar();

    public final void apresentar(){
        System.out.println("Instrumento: " + getNome() + " | Som: " + tocar());
        System.out.println();
    }

    public String getNome() {
        return nome;
    }
}
