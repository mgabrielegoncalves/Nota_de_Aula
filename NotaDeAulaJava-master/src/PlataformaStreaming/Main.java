package PlataformaStreaming;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Filme filme = null;
        int opcao;

        do {
            System.out.println("\nPLATAFORMA DE STREAMING");
            System.out.println("1 - Cadastrar um título");
            System.out.println("2 - Exibir detalhes do título");
            System.out.println("3 - Avaliar o título");
            System.out.println("4 - Calcular e exibir a média das avaliações");
            System.out.println("5 - Encerrar");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do filme: ");
                    String nome = sc.nextLine();

                    System.out.print("Digite o gênero: ");
                    String genero = sc.nextLine();

                    System.out.print("Digite o ano de lançamento: ");
                    int ano = sc.nextInt();

                    System.out.print("Digite a duração (em minutos): ");
                    int duracao = sc.nextInt();

                    filme = new Filme(nome, genero, ano, duracao);
                    System.out.println("Filme cadastrado com sucesso!");
                    break;

                case 2:
                    if (filme != null) {
                        filme.exibirDetalhes();
                    } else {
                        System.out.println("Nenhum filme cadastrado ainda!");
                    }
                    break;

                case 3:
                    if (filme != null) {
                        System.out.print("Digite sua nota (0 a 10): ");
                        int nota = sc.nextInt();
                        filme.avaliar(nota);
                    } else {
                        System.out.println("Cadastre um filme antes de avaliá-lo!");
                    }
                    break;

                case 4:
                    if (filme != null) {
                        double media = filme.calcularMediaAvaliacoes();
                        if (media == 0) {
                            System.out.println("O filme ainda não possui avaliações.");
                        } else {
                            System.out.printf("Média das avaliações: %.2f%n", media);
                        }
                    } else {
                        System.out.println("Nenhum filme cadastrado!");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        sc.close();
    }
}
