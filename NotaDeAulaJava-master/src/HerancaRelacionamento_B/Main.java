package HerancaRelacionamento_B;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cliente[] clientes = new Cliente[100];
        Vendedor[] vendedores = new Vendedor[100];
        Pedido[] pedidos = new Pedido[100];

        int totalClientes = 0;
        int totalVendedores = 0;
        int totalPedidos = 0;
        int numeroPedido = 1;

        while (true) {
            System.out.println("\n1. Cadastrar Cliente");
            System.out.println("2. Cadastrar Vendedor");
            System.out.println("3. Registrar Pedido");
            System.out.println("4. Listar Pedidos de Cliente");
            System.out.println("5. Listar Pedidos de Vendedor");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do cliente: ");
                    String nomeCliente = sc.nextLine();
                    System.out.print("CPF do cliente: ");
                    String cpf = sc.nextLine();
                    clientes[totalClientes++] = new Cliente(nomeCliente, cpf);
                    break;
                case 2:
                    System.out.print("Nome do vendedor: ");
                    String nomeVendedor = sc.nextLine();
                    System.out.print("Matrícula do vendedor: ");
                    String matricula = sc.nextLine();
                    vendedores[totalVendedores++] = new Vendedor(nomeVendedor, matricula);
                    break;
                case 3:
                    if (totalClientes == 0 || totalVendedores == 0) {
                        System.out.println("Cadastre pelo menos um cliente e um vendedor antes de registrar um pedido.");
                        break;
                    }

                    System.out.println("Escolha o cliente:");
                    for (int i = 0; i < totalClientes; i++) {
                        System.out.println((i + 1) + ". " + clientes[i].getNome());
                    }
                    int idxCliente = sc.nextInt() - 1;
                    sc.nextLine();

                    System.out.println("Escolha o vendedor:");
                    for (int i = 0; i < totalVendedores; i++) {
                        System.out.println((i + 1) + ". " + vendedores[i].getNome());
                    }
                    int idxVendedor = sc.nextInt() - 1;
                    sc.nextLine();

                    System.out.print("Data do pedido (dd/mm/aaaa): ");
                    String data = sc.nextLine();
                    System.out.print("Valor total: ");
                    double valor = sc.nextDouble();
                    sc.nextLine();

                    Pedido pedido = new Pedido(numeroPedido++, data, valor, clientes[idxCliente], vendedores[idxVendedor]);
                    pedidos[totalPedidos++] = pedido;
                    System.out.println("Pedido registrado com sucesso!");
                    break;
                case 4:
                    System.out.println("Escolha o cliente:");
                    for (int i = 0; i < totalClientes; i++) {
                        System.out.println((i + 1) + ". " + clientes[i].getNome());
                    }
                    int cIdx = sc.nextInt() - 1;
                    sc.nextLine();

                    System.out.println("Pedidos do cliente " + clientes[cIdx].getNome() + ":");
                    for (int i = 0; i < clientes[cIdx].getTotalPedidos(); i++) {
                        Pedido p = clientes[cIdx].getPedidos()[i];
                        System.out.println("Pedido #" + p.getNumero() + " - Data: " + p.getData() + " - Valor: " + p.getValorTotal());
                    }
                    break;
                case 5:
                    System.out.println("Escolha o vendedor:");
                    for (int i = 0; i < totalVendedores; i++) {
                        System.out.println((i + 1) + ". " + vendedores[i].getNome());
                    }
                    int vIdx = sc.nextInt() - 1;
                    sc.nextLine();

                    System.out.println("Pedidos emitidos pelo vendedor " + vendedores[vIdx].getNome() + ":");
                    for (int i = 0; i < vendedores[vIdx].getTotalPedidos(); i++) {
                        Pedido p = vendedores[vIdx].getPedidosEmitidos()[i];
                        System.out.println("Pedido #" + p.getNumero() + " - Data: " + p.getData() + " - Valor: " + p.getValorTotal());
                    }
                    break;
                case 6:
                    sc.close();
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
