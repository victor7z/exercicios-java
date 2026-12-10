package revisaoGeral01.Desafio.dominio;

public enum Plataforma {
    PC(1,"PC"){
        public double calcularTaxa(double preco){
            return 0;
        }
    },

    PLAYSTATION(2, "PlayStation"){
        public double calcularTaxa(double preco){
            return preco * 0.10;
        }
    },

    XBOX(3,"Xbox"){
        public double calcularTaxa(double preco){
            return preco * 0.08;
        }
    };

    private int codigo;
    private String nome;

    Plataforma(int codigo, String nome){
        this.codigo = codigo;
        this.nome = nome;
    }

    public int getCodigo(){
        return this.codigo;
    }

    public String getNome(){
        return this.nome;
    }

    public abstract double calcularTaxa(double preco);

    public static Plataforma buscarPorCodigo(int codigo){
        for (Plataforma plataforma : values()){
            if (plataforma.getCodigo() == codigo){
                return plataforma;
            }
        }
        return null;
    }


}
