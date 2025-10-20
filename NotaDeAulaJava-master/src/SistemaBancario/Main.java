package SistemaBancario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número da conta: ");
        String numero = sc.nextLine();

        System.out.print("Digite o nome do titular: ");
        String titular = sc.nextLine();

        ContaBancaria conta = new ContaBancaria(numero, titular);

        int opcao;
        do {
            System.out.println("\nEscolha uma opção");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Exibir dados da conta");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.printf("Saldo atual: R$ %.2f%n", conta.consultarSaldo());
                    break;
                case 2:
                    System.out.print("Valor para depósito: R$ ");
                    double dep = sc.nextDouble();
                    conta.depositar(dep);
                    break;
                case 3:
                    System.out.print("Valor para saque: R$ ");
                    double saque = sc.nextDouble();
                    conta.sacar(saque);
                    break;
                case 4:
                    conta.exibirDados();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}

