import Controller.FilmeController;
import Service.FilmeService;


import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FilmeService filmeService = new FilmeService();
        FilmeController filmeController = new FilmeController(filmeService);

        Integer resposta1;
        do {


            System.out.println("\n\n1: cadastrar filme");
            System.out.println("2: remover filme");
            System.out.println("3: editar filme");
            System.out.println("4: listar filmes");
            System.out.println("5: Buscar filme por titulo");
            System.out.println("6: Fechar programa");
            System.out.printf("Escolha a opção que deseja realizar: ");
            resposta1 = sc.nextInt();
            sc.nextLine();

            if(resposta1 > 6){
                System.out.println("\n\nOpção não encontrada, tente novamente");
            }

            switch (resposta1) {
                case 1:
                    System.out.println("\n\n----- Cadastrar filme -----");
                    filmeController.cadastrarFilme(sc);
                    break;

                case 2:
                    System.out.println("\n\n----- Remover filme -----");
                    filmeController.removerPorTitulo(sc);
                    break;

                case 3:
                    System.out.println("\n\n-----Editar filme-----");
                    filmeController.atualizarFilme(sc);
                    break;

                case 4:
                filmeController.listarFilmes();
                break;

                case 5:
                    filmeController.buscarFilmePorTitulo(sc);
            }

        }while (resposta1 != 6 );

        System.out.println("Programa encerrado");
    }
}