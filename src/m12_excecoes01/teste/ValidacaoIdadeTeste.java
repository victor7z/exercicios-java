package m12_excecoes01.teste;

public class ValidacaoIdadeTeste {
    static void main(String[] args) {
        int idade = 25;

        try {
            validarIdade(idade);
            System.out.println("Idade: " + idade);
        } catch (IllegalArgumentException a) {
            a.printStackTrace();
        }
        System.out.println("Fim do programa");

    }
    public static void validarIdade(int idade){
        if (idade < 0 || idade > 150){
           throw new  IllegalArgumentException("A idade digitada tem que ser de 0 a 150");
        }
        else {
            System.out.println("Idade valida");
        }
    }
}
