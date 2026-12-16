package poo06_interfaces.teste;


import poo06_interfaces.dominio.CalculadoraTaxa;
import poo06_interfaces.dominio.Cinema;
import poo06_interfaces.dominio.Show;

public class IngressoTeste {
    static void main(String[] args) {
        Cinema cinema = new Cinema("Filme ação", 40);
        Show show = new Show("Banda Gospel", 200);

        CalculadoraTaxa.relatorioTaxaCinema(cinema);
        System.out.println();
        CalculadoraTaxa.relatorioTaxaShow(show);

    }
}
