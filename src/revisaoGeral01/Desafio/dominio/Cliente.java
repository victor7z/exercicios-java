package revisaoGeral01.Desafio.dominio;

import java.time.LocalDate;

public final class Cliente {
    private String nome;
    private int anoNascimento;
    Carrinho carrinho;

    public Cliente(String nome, int anoNascimento){
        this.nome = nome;
        this.anoNascimento = anoNascimento;
    }

    public String getNome(){
        return this.nome;
    }

    public Carrinho getCarrinho(){
        return this.carrinho;
    }
    public void setCarrinho(Carrinho carrinho) {
        this.carrinho = carrinho;
    }

    public int getIdade(){
        return LocalDate.now().getYear() - anoNascimento;
    }
}
