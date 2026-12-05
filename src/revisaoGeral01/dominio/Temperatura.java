package revisaoGeral01.dominio;

public class Temperatura {
    static void main(String[] args) {
        int[] temperaturas = new int[5];
        temperaturas[0] = 22;
        temperaturas[1] = 25;
        temperaturas[2] = 19;
        temperaturas[3] = 30;
        temperaturas[4] = 24;

        int soma = 0;
        int maiorTemperatura = 0;
        for (int i = 0; i < temperaturas.length; i++) {
            soma += temperaturas[i];
            if (temperaturas[i] > maiorTemperatura){
                maiorTemperatura = temperaturas[i];
            }
        }
        int media = soma / temperaturas.length;
        System.out.println("Soma: "+ soma+ "| Maior: "+maiorTemperatura+"| Média: "+ media);

        String[] cidades = new String[]{"Santos","Campinas","São Paulo"};
        for (String cidade : cidades){
            System.out.println("Cidade: "+cidade);
        }

        int[][] vendas = {
                {3,5},{2,4,6},{10}
        };

        for (int i = 0; i <vendas.length; i++) {
            int totalDaSemana = 0;
            for (int j = 0; j <vendas[i].length ; j++) {
                totalDaSemana += vendas[i][j];
            }
            System.out.println("Semana "+(i+1)+": "+  totalDaSemana);
        }


    }
}
