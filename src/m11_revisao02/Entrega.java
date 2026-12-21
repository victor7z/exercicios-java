package m11_revisao02;

public abstract class Entrega {
    private String codigo;
    private double distancia;
    private Prioridade prioridade;

    public Entrega(String codigo, double distancia, Prioridade prioridade){
        this.codigo = codigo;
        this.distancia = distancia;
        this.prioridade = prioridade;
    }

    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
    public String getCodigo(){
        return this.codigo;
    }

    public void setDistancia(double distancia){
        this.distancia = distancia;
    }
    public double getDistancia(){
        return this.distancia;
    }

    public void setPrioridade(Prioridade prioridade){
        this.prioridade = prioridade;
    }
    public Prioridade getPrioridade(){
        return this.prioridade;
    }

    public abstract double calcularFrete();

    public double calcularTotal(){
        return calcularFrete() + prioridade.getTaxa();
    }


    @Override
    public String toString() {
        return "Entrega " + getCodigo() + " (" + getPrioridade() + ")";
    }

}
