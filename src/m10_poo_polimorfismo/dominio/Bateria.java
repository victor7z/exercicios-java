package m10_poo_polimorfismo.dominio;

public class Bateria extends Instrumento{

    public Bateria(String nome){
        super(nome);
    }

    @Override
    public String tocar(){
        return "Tum tá tum tum";
    }
}
