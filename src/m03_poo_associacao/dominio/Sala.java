package m03_poo_associacao.dominio;

public class Sala {
    private int numero;

    public Sala(int numero){
        this.numero = numero;
    }

    public void setNumero(int numero){
        this.numero = numero;
    }

    public int getNumero(){
        return this.numero;
    }
}
