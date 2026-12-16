package revisaoGeral01.dominio.reforco;

public class Smartphone implements Carregavel, Conectavel {
    private int bateria;



    public Smartphone(int bateria){
        this.bateria = bateria;
    }

    @Override
     public void carregar(int quantidade) {
        bateria += quantidade;
        if (bateria > BATERIA_MAXIMA){
            bateria = BATERIA_MAXIMA;
            System.out.println("Bateria: "+ bateria + "%");
        }
    }

    @Override
    public void conectavel(String rede) {
        System.out.println("Conectando em " + rede);
    }


}
