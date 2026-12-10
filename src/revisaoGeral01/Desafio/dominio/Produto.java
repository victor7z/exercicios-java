package revisaoGeral01.Desafio.dominio;

public abstract class Produto {
    private static int contador;
    private final int codigo;
    protected String nome;
    protected double preco;

    static {
        System.out.println("loja de Games Carregada!");
    }

    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
        contador++;
        this.codigo = contador;
    }

    public final int getCodigo(){
        return this.codigo;
    }

    public String getNome(){
        return this.nome;
    }

    public double getPreco(){
        return this.preco;
    }
    public void setPreco(double preco){
        if (preco > 0){
            this.preco = preco;
            return;
        }
        System.out.println("Preço inválido");
    }

    public abstract double calcularPrecoFinal();

    @Override
    public String toString(){
        return "#" + codigo + "" + nome + " | R$ " + preco;
    }

}
