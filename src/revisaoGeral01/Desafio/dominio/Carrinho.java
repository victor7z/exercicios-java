package revisaoGeral01.Desafio.dominio;

public class Carrinho implements Pagavel, Imprimivel{
    private  Cliente cliente;
    private Jogo[] jogos;
    private Acessorio[] acessorios;
    private int qtdJogos;
    private int qtdAcessorios;
    private double percentualDesconto;

    {
        jogos = new Jogo[5];
        acessorios = new Acessorio[5];
    }

    public Carrinho(Cliente cliente){
        this.cliente = cliente;
    }

    public void adicionar(Jogo jogo){
        if (cliente.getIdade() < jogo.getClassificacao()){
            System.out.println("O jogo não é permitido para sua idade!");
        } else if (qtdJogos == jogos.length) {
            System.out.println("Carrinho cheio!");
        }
        else {
            jogos[qtdJogos] = jogo;
            qtdJogos++;
            System.out.println(jogo + "adicionado");
        }
    }

    public void adicionar(Acessorio acessorio){
        if (qtdAcessorios == acessorios.length){
            System.out.println("Carrinho cheio");
        }
        else {
            acessorios[qtdAcessorios] = acessorio;
            qtdAcessorios++;
            System.out.println(acessorio + "adicionado");
        }
    }

    public void adicionarVarios(Acessorio... novos){
        for (Acessorio acessorio : novos){
            adicionar(acessorio);
        }
    }

    public void aplicarDesconto(double percentual){
        if(Pagavel.descontoPermitido(percentual)){
            this.percentualDesconto = percentual;
        }
        else{
            System.out.println("Desconto acima do permitido");
        }
    }

    @Override
    public double calcularTotal() {
        double soma = 0;
        for (int i = 0; i <qtdJogos ; i++) {
            soma += jogos[i].calcularPrecoFinal();
        }

        for (int i = 0; i <qtdAcessorios ; i++) {
            soma += acessorios[i].calcularPrecoFinal();
        }

        return soma * (1 - percentualDesconto);
    }

    @Override
    public void imprimirResumo() {
        System.out.println(cliente.getNome());

        for (int i = 0; i <qtdJogos ; i++) {
            System.out.println(jogos[i]);
        }

        for (int i = 0; i <qtdAcessorios ; i++) {
            System.out.println(acessorios[i]);
        }

        System.out.println(calcularTotal());
    }



}
