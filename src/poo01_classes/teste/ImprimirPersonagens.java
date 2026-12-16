package poo01_classes.teste;

import poo01_classes.dominio.Personagens;

public class ImprimirPersonagens {
        public void imprimir(Personagens personagens){
            System.out.println("=====================");
            System.out.println(personagens.nome);
            System.out.println(personagens.idade);
            System.out.println(personagens.nivel);
        }

}
