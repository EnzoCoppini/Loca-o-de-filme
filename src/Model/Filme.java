package Model;

import java.time.LocalTime;

public class Filme {


    //declaraçao de variaveis
    private String titulo;

    private LocalTime duracao;

    private String genero;

    private String descricao;

    private Integer idadeMinima;

    private Integer anoLancamento;

    //metodo construtor
    public Filme(String titulo, LocalTime duracao, String genero, String descricao, Integer idadeMinima, Integer anoLancamento) {
        this.titulo = titulo;
        this.duracao = duracao;
        this.genero = genero;
        this.descricao = descricao;
        this.idadeMinima = idadeMinima;
        this.anoLancamento = anoLancamento;
    }

    public Filme(){};

    //metodos getters e setters
    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public LocalTime getDuracao() {
        return duracao;
    }

    public void setDuracao(LocalTime duracao) {
        this.duracao = duracao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getIdadeMinima() {
        return idadeMinima;
    }

    public void setIdadeMinima(Integer idadeMinima) {
        this.idadeMinima = idadeMinima;
    }

    public Integer getAnoLancamento(){
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento){
        this.anoLancamento = anoLancamento;
    }

    @Override
    public String toString() {
        return "\nTitulo: " + titulo +
                " \nDuração: " + duracao +
                " \nGênero: " + genero +
                " \nDescrição: " + descricao +
                " \nIdade minima: " + idadeMinima +
                " \nAno Lançamento: " + anoLancamento ;
    }

}
