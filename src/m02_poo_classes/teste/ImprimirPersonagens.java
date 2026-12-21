package m02_poo_classes.teste;

import m02_poo_classes.dominio.Personagens;

public class ImprimirPersonagens {
        public void imprimir(Personagens personagens){
            System.out.println("=====================");
            System.out.println(personagens.nome);
            System.out.println(personagens.idade);
            System.out.println(personagens.nivel);
        }

}
