import br.com.gabriel.screenmatch.calculos.FiltroRecomendacao;
import br.com.gabriel.screenmatch.modelos.Episodio;
import br.com.gabriel.screenmatch.modelos.Filme;
import br.com.gabriel.screenmatch.modelos.Serie;
import br.com.gabriel.screenmatch.calculos.calculadoraDeTempo;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        Filme favorito = new Filme("O Poderoso chefão", 1970);

        favorito.setNome("O poderoso chefão");
        favorito.setAnoDeLancamento(1970);
        favorito.setDuracaoEmMinutos(180);
        favorito.setIncluidoNoPlano(true);
        System.out.println("Duração do filme: " + favorito.getDuracaoEmMinutos());

        favorito.exibeFichaTecnica();
        favorito.avalia(9);
        favorito.avalia(8);
        favorito.avalia(9);

        System.out.println(String.format("Nota média de avaliações do filme: %.2f",favorito.pegaMedia()));

        System.out.println("Total de avaliações: " + favorito.getTotalDeAvaliacoes());

        Serie lost = new Serie();

        lost.setNome("Lost");
        lost.setAnoDeLancamento(2000);
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(12);
        lost.setMinutosPorTemporada(50);

        System.out.println("Duração para maratonar Lost: " + lost.getDuracaoEmMinutos());

        Filme outroFilme = new Filme("Avatar", 2023);
        outroFilme.setDuracaoEmMinutos(200);


        calculadoraDeTempo calculadora = new calculadoraDeTempo();
        calculadora.inclui(favorito);
        calculadora.inclui(outroFilme);
        calculadora.inclui(lost);
        System.out.println(calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(favorito);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(lost);
        episodio.setTotalVisualizacoes(300);
        filtro.filtra(episodio);

        var filmeDoPaulo = new Filme("Dogville", 2003);
        filmeDoPaulo.setAnoDeLancamento(2003);
        filmeDoPaulo.avalia(10);
        ArrayList<Filme> listaDeFilmes = new ArrayList<>();

        listaDeFilmes.add(filmeDoPaulo);
        listaDeFilmes.add(favorito);
        listaDeFilmes.add(outroFilme);
        System.out.println("Tamanho da lista " + listaDeFilmes.size());
        System.out.println("Primeiro filme " + listaDeFilmes.get(0).getNome());
        System.out.println(listaDeFilmes);

//        System.out.println("Tempo do Filme: " + listaDeFilmes.get(0).getDuracaoEmMinutos());

        System.out.println("toString do Filme: " + listaDeFilmes.get(0).toString());

        ArrayList<Serie> listaDeSeries = new ArrayList<>();

        listaDeSeries.add(lost);
        System.out.println("Nome da Série: " + listaDeSeries.get(0).getNome());





    }

}