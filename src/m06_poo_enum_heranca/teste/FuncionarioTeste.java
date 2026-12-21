package m06_poo_enum_heranca.teste;

import m06_poo_enum_heranca.dominio.Cargo;
import m06_poo_enum_heranca.dominio.Funcionario;
import m06_poo_enum_heranca.dominio.Gerente;

import java.util.Scanner;

public class FuncionarioTeste {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite Seu nome: ");
        String nome = input.nextLine();

        Funcionario funcionario1 = new Funcionario(nome, Cargo.ESTAGIARIO);

        funcionario1.exibirDados();

        Gerente gerente1 = new Gerente("JC",Cargo.GERENTE,100);
        gerente1.exibirDados();
    }
}
