package revisaoGeral01.dominio;

public interface Exportavel {
    int VERSAO_FORMATO = 2;

    void exportar();

    static void exibirInfo(){
        System.out.println("Formato de exportação versão " + VERSAO_FORMATO);
    }
}
