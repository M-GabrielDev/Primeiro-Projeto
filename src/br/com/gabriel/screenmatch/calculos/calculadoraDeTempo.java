package br.com.gabriel.screenmatch.calculos;
import br.com.gabriel.screenmatch.modelos.Titulo;

public class calculadoraDeTempo {

    private int tempoTotal;

    public int getTempoTotal() {
        return tempoTotal;
    }

//    public void inclui(Filme f) {
//        tempoTotal += f.getDuracaoEmMinutos();
//    }
//    public void inclui(Serie f) {
//        tempoTotal += f.getDuracaoEmMinutos();
//    }

    public void inclui(Titulo titulo) {
        System.out.println("Adicionado duração em minutos de " + titulo);
        this.tempoTotal += titulo.getDuracaoEmMinutos();
    }


}
