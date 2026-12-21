package m04_poo_heranca.teste;

import m04_poo_heranca.dominio.Funcionario;
import m04_poo_heranca.dominio.Pessoa;

public class HerancaTeste {
    static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("joão");
        Funcionario funcionario1 = new Funcionario("jorge",2999);

        pessoa1.imprime();
        System.out.println("===========");
        funcionario1.imprime();
    }

}
