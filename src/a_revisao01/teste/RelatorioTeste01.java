package a_revisao01.teste;

import a_revisao01.dominio.Etiqueta;
import a_revisao01.dominio.Exportavel;
import a_revisao01.dominio.Relatorio;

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
