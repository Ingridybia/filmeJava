package Menu;

import java.util.ArrayList;
import java.util.Scanner;
import Model.Filme;

public class Menu {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);
        ArrayList<Filme> lista = new ArrayList<>();

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n===== MENU FILMES =====");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Listar filmes");
            System.out.println("3 - Aplicar desconto");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {

                System.out.print("Titulo: ");
                String titulo = sc.nextLine();

                System.out.print("Genero: ");
                String genero = sc.nextLine();

                System.out.print("Duracao: ");
                int duracao = sc.nextInt();

                System.out.print("Preco: ");
                double preco = sc.nextDouble();
                sc.nextLine();

                Filme f = new Filme(titulo, genero, duracao, preco);
                lista.add(f);

                System.out.println("Filme cadastrado!");

            } else if (opcao == 2) {

                if (lista.isEmpty()) {
                    System.out.println("Nenhum filme cadastrado.");
                } else {
                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println("\nID: " + i);
                        System.out.println(lista.get(i));
                    }
                }

            } else if (opcao == 3) {

                System.out.print("Digite o ID do filme: ");
                int id = sc.nextInt();

                if (id >= 0 && id < lista.size()) {

                    System.out.print("Desconto (%): ");
                    double desc = sc.nextDouble();

                    lista.get(id).aplicarDesconto(desc);
                    System.out.println("Desconto aplicado!");

                } else {
                    System.out.println("ID invalido!");
                }

            } else if (opcao == 4) {

                System.out.println("Saindo...");

            } else {

                System.out.println("Opcao invalida!");
            }
        }

        sc.close();
    }
}