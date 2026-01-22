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

        System.out.print("Duração (ex: 02:20)");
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

        System.out.print("Titulo: ");
        filmeAtualizado.setTitulo(sc.nextLine());

        System.out.print("Duração: ");
        filmeAtualizado.setDuracao(LocalTime.parse(sc.nextLine()));

        System.out.print("Gênero: ");
        filmeAtualizado.setGenero(sc.nextLine());

        System.out.print("Descrição: ");
        filmeAtualizado.setDescricao(sc.nextLine());

        System.out.println("Idade minima: ");
        filmeAtualizado.setIdadeMinima(sc.nextInt());

        System.out.println("Ano de lançamento: ");
        filmeAtualizado.setIdadeMinima(sc.nextInt());

        sc.nextLine();

        filmeService.atualizarFilme(tituloAntigo,filmeAtualizado);

        System.out.println("Filme atualizado com sucesso!");
    }

    public void listarFilmes(){

        if (filmeService.listarFilmes().isEmpty()){
            System.out.println("Nenhum filme cadastrado");

        }
        for (Filme f : filmeService.listarFilmes()){
            System.out.println(
                            "Titulo: " + f.getTitulo() +
                            " Duração: " + f.getDuracao() +
                            " Gênero: " + f.getGenero() +
                            " Descrição: " + f.getDescricao() +
                            " Idade minima: " + f.getIdadeMinima() +
                            " Ano Lançamento: " + f.getAnoLancamento()
            );
        }
    }



}
