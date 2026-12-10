package revisaoGeral01.Desafio.dominio;

public class Acessorio extends Produto{
    private int garantiaMeses;

    public Acessorio(String nome, double preco, int garantiaMeses){
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecoFinal() {
        return garantiaMeses > 12? preco + 20 : preco;
    }

    @Override
    public String toString() {
        return  super.toString() + " | Final: R$ " + calcularPrecoFinal();
    }
}
