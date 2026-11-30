package revisaoGeral01.dominio;

public class CaixaLoja {
    static void main(String[] args) {
        double valorCompra = 350;
        double desconto = 0;
        String tipoCliente = (valorCompra > 1000? "Vip" : "Comum");

        if (valorCompra <=100){
            desconto = 0;
        }
        else if(valorCompra >100 && valorCompra <=500){
            desconto = 0.05 * valorCompra;
        }
        else{
            desconto = 0.1 * valorCompra;
        }


        double valorFinal = valorCompra - desconto;
        System.out.println("Desconto: "+ desconto);
        System.out.println("Valor Final: "+ valorFinal);
        System.out.println("Tipo Cliente: "+ tipoCliente);

        int diaSemana = 7;
        switch (diaSemana){
            case 1:
                System.out.println("Domingo , Fim de semana");
                break;
            case 2:
                System.out.println("Segunda, Dia útil");
                break;
            case 3:
                System.out.println("Terça, Dia útil");
                break;
            case 4:
                System.out.println("Quarta, Dia útil");
                break;
            case 5:
                System.out.println("Quinta, Dia útil");
                break;
            case 6:
                System.out.println("Sexta, Dia útil");
                break;
            case 7:
                System.out.println("Sabado, Fim de semana");
                break;
        }
    }
}
