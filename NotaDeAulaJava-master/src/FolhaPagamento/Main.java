package FolhaPagamento;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a matrícula do funcionário: ");
        String matricula = sc.nextLine();

        System.out.print("Digite o nome do funcionário: ");
        String nome = sc.nextLine();

        System.out.print("Digite o salário bruto: ");
        double salarioBruto = sc.nextDouble();

        Funcionario f = new Funcionario(matricula, nome, salarioBruto);

        f.exibirContracheque();

        sc.close();
    }
}
