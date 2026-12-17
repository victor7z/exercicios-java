package poo08_polimorfismo.dominio;

public class Guitarra extends Violao{

    public Guitarra(String nome){
        super(nome);
    }

    @Override
    public String tocar(){
        return "Distorção no talo!";
    }
}
