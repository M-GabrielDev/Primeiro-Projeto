package br.com.gabriel.screenmatch.principal;

import br.com.gabriel.screenmatch.modelos.Filme;
import br.com.gabriel.screenmatch.modelos.Serie;
import br.com.gabriel.screenmatch.modelos.Titulo;

import java.util.ArrayList;

public class PrincipalComListas {
    public static void main(String[] args) {
        Filme favorito = new Filme("O Poderoso chefão", 1970);
        Filme outroFilme = new Filme("Avatar", 2023);
        var filmeDoPaulo = new Filme("Dogville", 2003);
        Serie lost = new Serie();




        ArrayList<Titulo> lista = new ArrayList<>();

        lista.add(filmeDoPaulo);
        lista.add(favorito);
        lista.add(outroFilme);
        lista.add(lost);
    }
}
