package Controller;

import Model.Filme;
import Service.FilmeService;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class FilmeController {

    private FilmeService filmeService;

    public FilmeController(FilmeService filmeService){
        this.filmeService = filmeService;
    }

    public void cadastrarFilme(Scanner sc){

        Filme filme = new Filme();

        System.out.print("Titulo: ");
        filme.setTitulo(sc.nextLine());

        System.out.print("Duração (ex: 02:20): ");
        filme.setDuracao(LocalTime.parse(sc.nextLine()));

        System.out.print("Gênero: ");
        filme.setGenero(sc.nextLine());

        System.out.print("Descrição: ");
        filme.setDescricao(sc.nextLine());

        System.out.print("Idade minima: ");
        filme.setIdadeMinima(sc.nextInt());

        System.out.print("Ano de lançamento: ");
        filme.setAnoLancamento(sc.nextInt());

        sc.nextLine();

        filmeService.cadastrarFilme(filme);

        System.out.println("Filme cadastrado com sucesso!");

    }

    public void removerPorTitulo(Scanner sc){
        System.out.print("Digite o nome do filme que será removido: ");
        String filmeRemovido = sc.nextLine();

        if(filmeService.removerPorTitulo(filmeRemovido)){
            System.out.println("Filme removido com sucesso!");
        }else {
            System.out.println("Filme não encontrado");
        }

    }

    public void atualizarFilme(Scanner sc){

        System.out.print("Digite o nome do filme que será atualizado: ");
        String tituloAntigo = sc.nextLine();

        Filme filmeExistente = filmeService.buscarPorTitulo(tituloAntigo);

        if (filmeExistente == null){
            System.out.println("Filme não encontrado");
            return;
        }

        Filme filmeAtualizado = new Filme();

        System.out.println("Filme encontrado");

        System.out.print("Novo titulo: ");
        filmeAtualizado.setTitulo(sc.nextLine());

        System.out.print("Nova duração: ");
        filmeAtualizado.setDuracao(LocalTime.parse(sc.nextLine()));

        System.out.print("Novo gênero: ");
        filmeAtualizado.setGenero(sc.nextLine());

        System.out.print("Nova descrição: ");
        filmeAtualizado.setDescricao(sc.nextLine());

        System.out.print("Nova idade minima: ");
        filmeAtualizado.setIdadeMinima(sc.nextInt());

        System.out.print("Novo ano de lançamento: ");
        filmeAtualizado.setAnoLancamento(sc.nextInt());

        sc.nextLine();

        filmeService.atualizarFilme(tituloAntigo,filmeAtualizado);

        System.out.println("Filme atualizado com sucesso!");
    }

    public void listarFilmes(){

        if (filmeService.listarFilmes().isEmpty()){
            System.out.println("\n\nNenhum filme cadastrado");

        }
        for (Filme f : filmeService.listarFilmes()){
            System.out.println(
                    "\n--------------------" +
                            "\nTitulo: " + f.getTitulo() +
                            " \nDuração: " + f.getDuracao() +
                            " \nGênero: " + f.getGenero() +
                            " \nDescrição: " + f.getDescricao() +
                            " \nIdade minima: " + f.getIdadeMinima() +
                            " \nAno Lançamento: " + f.getAnoLancamento()
            );
        }
    }
    public void buscarFilmePorTitulo(Scanner sc){

        if (filmeService.listarFilmes().isEmpty()){
            System.out.println("Nenhum filme cadastrado");
            return;
        }

        System.out.print("Digite o nome do titulo que está buscando: ");
        String titulo = sc.nextLine();

        Filme filme = filmeService.buscarPorTitulo(titulo);

        if (filme!= null){
            System.out.println("Filme encontrado\n");
            System.out.println(filme);
        }else {
            System.out.println("Nenhum filme encontrado com esse titulo");
        }
    }
}
