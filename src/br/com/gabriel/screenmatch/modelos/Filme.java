package br.com.gabriel.screenmatch.modelos;
import br.com.gabriel.screenmatch.calculos.classificavel;
import br.com.gabriel.screenmatch.modelos.Filme;

public class Filme extends Titulo implements classificavel {

    private String diretor;

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public Filme(String nome, int anoDeLancamento){
        this.setNome(nome);
        this.setAnoDeLancamento(anoDeLancamento);
    }
    @Override
    public int getClassificacao() {
        return 0;
    }

    @Override
    public String toString() {
        return "Filme: " + getNome() + "(" + getAnoDeLancamento() + ")";
    }
}

