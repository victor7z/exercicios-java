package revisaoGeral01.dominio.reforco;

public interface Carregavel {
    int BATERIA_MAXIMA = 100;

    void carregar(int quantidade);

    static boolean nivelValido(int nivel){
        return nivel > 0 && nivel <= BATERIA_MAXIMA? true : false;
    }

}
