package revisaoGeral01.OrientacaoAObjetos;

public class Produto {
    private String nome;
    private String categoria;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public Produto(String nome, String categoria, double preco, int estoque){
        this(nome,preco);
        this.categoria = categoria;
        this.estoque = estoque;
    }

    public void imprime(){
        System.out.println("===PRODUTO===");
        System.out.println("NOME: "+ this.nome);
        System.out.println("CATEGORIA: "+ this.categoria);
        System.out.println("PREÇO: "+ this.preco);
        System.out.println("ESTOQUE: "+ this.estoque);
    }


    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return this.nome;
    }

    public void setCategoria(String categoria){
        this.categoria = categoria;
    }
    public String getCategoria(){
        return this.categoria;
    }

    public void setPreco(double preco){
        if(preco >0){
            this.preco = preco;
        }else {
            System.out.println("Preço invalido");
        }
    }
    public double getPreco(){
        return this.preco;
    }

    public void setEstoque(int estoque){
        this.estoque = estoque;
    }
    public int getEstoque(){
        return this.estoque;
    }

    public void entrada(int quantidade){
        this.estoque += quantidade;
    }
    public void entrada(int quantidade, String motivo){
        this.estoque += quantidade;
        System.out.println("Motivo da Entrada: "+motivo);
    }

}
