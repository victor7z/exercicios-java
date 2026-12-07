package revisaoGeral01.teste;

import java.time.LocalDate;
import java.util.Scanner;

public class LeituraTeclado {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite seu Nome:");
        String nome = input.nextLine();

        System.out.print("Digite o ano de Nascimento:");
        int anoNascimento = input.nextInt();
        int anoAtual = LocalDate.now().getYear();
        int idade = anoAtual - anoNascimento;
        System.out.println(nome + ", Você tem "+ idade+ " Anos");

        System.out.println("Escolha 1 - IDADE EM MESES | 2 - MAIOR DE IDADE? | 3 - SAIR");
        int escolha = input.nextInt();

        switch (escolha){
            case 1:
                System.out.println("Você tem "+ (idade*12)+ " meses");
                break;
            case 2:
                System.out.println("Maior de Idade: "+ (idade >= 18));
                break;
            case 3:
                System.out.println("Programa encerrado!");
                break;
            default:
                System.out.println("Escolha invalida!");
        }




    }
}
