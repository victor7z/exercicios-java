package m09_revisao01.teste;

import m09_revisao01.dominio.Atleta;
import m09_revisao01.dominio.Clube;
import m09_revisao01.dominio.Estadio;

public class ClubeTeste01 {
    static void main(String[] args) {
        Clube clube01 = new Clube();
        clube01.setNome("Leões FC");

        Estadio estadio01 = new Estadio();
        estadio01.setNome("Arena Central");
        estadio01.setCidade("São Paulo");

        clube01.setEstadio(estadio01);
        clube01.imprime();

        Atleta atleta01 = new Atleta();
        Atleta atleta02 = new Atleta();
        atleta01.setNome("Carlos");
        atleta02.setNome("Diego");

        Atleta[] atletas = new Atleta[]{atleta01,atleta02};

        clube01.setAtletas(atletas);
        atleta01.setClube(clube01);

        clube01.imprime();
        System.out.println("=========");
        atleta01.imprime();



    }
}
