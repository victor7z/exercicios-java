package revisaoGeral01.dominio;

public enum TipoIngresso {
    INTEIRA(1, "Inteira"){
        @Override
        public double calcularPreco(double precoBase) {
            return precoBase;
        }
    }, MEIA(2, "Meia"){
        @Override
        public double calcularPreco(double precoBase) {
            return precoBase/2;
        }
    }, VIP(3, "Vip"){
        @Override
        public double calcularPreco(double precoBase) {
            return precoBase * 1.5;
        }
    };
    private int codigo;
    private String nomeExibido;

    TipoIngresso(int codigo, String nomeExibido) {
        this.codigo = codigo;
        this.nomeExibido = nomeExibido;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNomeExibido() {
        return nomeExibido;
    }

    public abstract double calcularPreco(double precoBase);

    public static TipoIngresso buscarCodigo(int codigo){
        for (TipoIngresso tipo : values()){
            if (tipo.getCodigo() == codigo){
                return tipo;
            }
        }
        return null;
    }
}
