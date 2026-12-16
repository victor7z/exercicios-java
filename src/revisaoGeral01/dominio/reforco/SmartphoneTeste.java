package revisaoGeral01.dominio.reforco;

public class SmartphoneTeste {
    static void main(String[] args) {
        Smartphone smartphone = new Smartphone(20);
        smartphone.carregar(50);
        smartphone.carregar(50);
        smartphone.conectavel("Casa_5G");
        System.out.println(Carregavel.nivelValido(150));

    }
}
