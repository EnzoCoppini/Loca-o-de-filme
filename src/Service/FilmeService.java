package Service;

import Model.Filme;


import java.util.ArrayList;
import java.util.Iterator;


public class FilmeService {

    private ArrayList<Filme> listaFilmes = new ArrayList<>();

    public void cadastrarFilme(Filme filme){
        listaFilmes.add(filme);
    }

    public Boolean removerPorTitulo(String titulo){
        Iterator<Filme> it = listaFilmes.iterator();
        while (it.hasNext()){
            Filme f = it.next();
            if (f.getTitulo().equalsIgnoreCase(titulo)){
                it.remove();
                return true;
            }
        }
        return false;
    }

    public Filme buscarPorTitulo(String titulo){
        for(Filme f : listaFilmes){
            if(f.getTitulo().equalsIgnoreCase(titulo)){
                return f;
            }
        }
        return null;
    }

    public Boolean atualizarFilme(String tituloAntigo ,Filme dadosNovos){
        for (Filme f: listaFilmes){
            if (f.getTitulo().equalsIgnoreCase(tituloAntigo)){

                f.setTitulo(dadosNovos.getTitulo());
                f.setDuracao(dadosNovos.getDuracao());
                f.setGenero(dadosNovos.getGenero());
                f.setDescricao(dadosNovos.getDescricao());
                f.setIdadeMinima(dadosNovos.getIdadeMinima());
                f.setAnoLancamento(dadosNovos.getAnoLancamento());

                return true;
            }
        }
        return false;
    }


    public ArrayList<Filme> listarFilmes(){
        return listaFilmes;
    }
}

