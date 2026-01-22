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




    /*public void cadastrarFilme(Scanner sc){
        Filme novoFilme = new Filme();

        System.out.print("\nTitulo: ");
        String titulo = sc.nextLine();
        novoFilme.setTitulo(titulo);

        System.out.print("Duração (ex: 02:30): ");
        String duracao = sc.nextLine();
        novoFilme.setDuracao(LocalTime.parse(duracao));

        System.out.print("Gênero: ");
        String genero = sc.nextLine();
        novoFilme.setGenero(genero);

        System.out.print("Descrição: ");
        String descricao = sc.nextLine();
        novoFilme.setDescricao(descricao);

        System.out.print("Idade minima: ");
        Integer idadeMinima = sc.nextInt();
        novoFilme.setIdadeMinima(idadeMinima);

        System.out.print("Ano de lançamento: ");
        Integer anoLancamento = sc.nextInt();
        novoFilme.setAnoLancamento(anoLancamento);
        sc.nextLine();

        listaFilmes.add(novoFilme);
        System.out.println("Filme cadastrado com sucesso!!");
    }

    /*public Boolean removerFilme(String titulo){
        return listaFilmes.removeIf(f -> f.getTitulo().equalsIgnoreCase(titulo));
    }

    public void removerFilme(Scanner sc){

        System.out.print("Digite o titulo do filme que será removido: ");
        String titulo = sc.nextLine();

        Boolean removido = listaFilmes.removeIf(f -> f.getTitulo().equalsIgnoreCase(titulo));

        if (removido){
            System.out.println("Filme removido com sucesso!");
        }else {
            System.out.println("Filme não encontrado");
        }
    }


    public void listarFilmes(){
        if(listaFilmes.isEmpty()){
            System.out.println("\n\nNenhum filme cadastrado");
        }else{
            System.out.println("\n\n----- Filmes cadastrados -----");
            for(Filme f: listaFilmes){

                System.out.println(f);
                System.out.println("----------");

            }
        }
    }

    public void atualizarFilme(String tituloOriginal, Scanner sc){

            Filme filmeEncontrado = null;

            for(Filme f : listaFilmes){
                if(f.getTitulo().equalsIgnoreCase(tituloOriginal)){
                    filmeEncontrado = f;
                    break; //se encontrar o filme, para o loop
                }
            }

            if (filmeEncontrado!= null){ //verifica se o filme encontrado não é nulo
                    System.out.println("\nFilme encontrado");
                    System.out.print("\n\nDigite o novo titulo: ");
                    String novoTitulo = sc.nextLine();
                    filmeEncontrado.setTitulo(novoTitulo);

                    System.out.print("Digite a nova duração (ex 02:30): ");
                    String novoTempo = sc.nextLine();
                    filmeEncontrado.setDuracao(LocalTime.parse(novoTempo));

                    System.out.print("Digite o novo gênero: ");
                    String novoGenero = sc.nextLine();
                    filmeEncontrado.setGenero(novoGenero);

                    System.out.print("Digite a nova descrição: ");
                    String novaDescricao = sc.nextLine();
                    filmeEncontrado.setDescricao(novaDescricao);

                    System.out.print("Digite a nova idade minima: ");
                    Integer novaIdadeMinima = sc.nextInt();
                    filmeEncontrado.setIdadeMinima(novaIdadeMinima);
                    sc.nextLine();

                    System.out.print("Digite o ano de lançamento: ");
                    Integer novoAnoLancamento = sc.nextInt();
                    filmeEncontrado.setAnoLancamento(novoAnoLancamento);

                    System.out.println("Filme atualizado com sucesso!");

                }else {
                    System.out.println("Filme não encontrado");
            }

     */

}

