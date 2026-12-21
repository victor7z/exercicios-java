package m07_poo_interfaces.teste;


import m07_poo_interfaces.dominio.CalculadoraTaxa;
import m07_poo_interfaces.dominio.Cinema;
import m07_poo_interfaces.dominio.Show;

public class IngressoTeste {
    static void main(String[] args) {
        Cinema cinema = new Cinema("Filme ação", 40);
        Show show = new Show("Banda Gospel", 200);

        CalculadoraTaxa.relatorioTaxaCinema(cinema);
        System.out.println();
        CalculadoraTaxa.relatorioTaxaShow(show);

    }
}
