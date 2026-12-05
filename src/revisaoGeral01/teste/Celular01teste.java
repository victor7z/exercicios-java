package revisaoGeral01.teste;

import revisaoGeral01.OrientacaoAObjetos.Celular;

public class Celular01teste {
    static void main(String[] args) {
        Celular celular01 = new Celular();
        celular01.marca = "Xiaomi";
        celular01.modelo = "Poco X7 pro";
        celular01.armazenamento = 250;
        celular01.preco = 2500;

        System.out.println(celular01.marca);
        System.out.println(celular01.modelo);
        System.out.println(celular01.armazenamento);
        System.out.println(celular01.preco);
        System.out.println("=============");
        Celular celular02 = celular01;
        celular02.preco = 1500;
        System.out.println(celular01.preco); /* o preço mudou pq c2 esta fazendo referencia ao mesmo objeto que c1 tbm faz referencia, note abaixo
         caso eu mude o valor de c1 tbm vou mudar valor de c2*/

        celular01.preco = 2000;
        System.out.println(celular02.preco);
    }
}
