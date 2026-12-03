package revisaoGeral01.dominio;

public class Lacos {
    static void main(String[] args) {

        System.out.println("TABUADA DO 7");
        for (int i = 1; i <=10 ; i++) {
            System.out.println(i+ " x 7 = "+(i*7));
        }
        int contador = 5;
        System.out.println("contador até 5");
        while(contador >0){
            System.out.println(contador--);
        }

        int tentativas = 10;
        do {
            System.out.println("Tentativa: "+ tentativas);
        }while(tentativas <3);

        for (int i = 1; i <=10 ; i++) {
            if (i % 3 == 0){
                continue;
            }
            System.out.println(i);
        }

        int meta = 1000;
        int total= 0;
        for (int mes = 1; mes <=12 ; mes++) {
            total+=150;
            if (total >= meta){
                System.out.println("Meta atingida no mês "+ mes + " com: "+ total);
                break;
            }
        }

    }
}
