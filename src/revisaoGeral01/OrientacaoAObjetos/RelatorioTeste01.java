package revisaoGeral01.OrientacaoAObjetos;

import revisaoGeral01.dominio.Etiqueta;
import revisaoGeral01.dominio.Exportavel;
import revisaoGeral01.dominio.Relatorio;

public class RelatorioTeste01 {
    static void main(String[] args) {
        Relatorio relatorio01 = new Relatorio("Vendas Novembro");

        relatorio01.imprimir();
        relatorio01.exportar();

        Exportavel.exibirInfo();
        System.out.println("Versão: " + Exportavel.VERSAO_FORMATO);

        Etiqueta etiqueta = new Etiqueta("Caixa 01");
        etiqueta.imprimir();
    }
}
