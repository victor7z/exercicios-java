package m11_revisao02;

public enum Prioridade {
    NORMAL(0.0), EXPRESSA(10.0);
    private double taxa;

    Prioridade(double taxa) {
        this.taxa = taxa;
    }

    public double getTaxa() {
        return taxa;
    }
}
