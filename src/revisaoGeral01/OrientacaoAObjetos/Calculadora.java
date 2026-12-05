package revisaoGeral01.OrientacaoAObjetos;

public class Calculadora {

    public void somaDoisNumeros(int num1, int num2){
        System.out.println(num1 + num2);
    }

    public int multiplica(int a, int b){
        int resultado = a * b;
        System.out.println(resultado);
        return resultado;
    }

    public double divide(double a, double b){
        if(b == 0){
            System.out.println("Não existe divisão por zero");
            return 0;
        }else{
            double resultadoDaDivisao = a /b;
            return resultadoDaDivisao;
        }
    }

    public void alteraDoisNumero(int num){
        num = 99;
    }

    public void somaVarios(int... numeros){
        int soma = 0;
        for (int numero : numeros){
            soma += numero;
        }
        System.out.println(soma);
    }

}
