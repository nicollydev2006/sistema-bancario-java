import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Banco banco = new Banco();

        int opcao;

        do {

            System.out.println("\n===== SISTEMA BANCÁRIO =====");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Listar contas");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Nome do titular: ");
                    String nome = scanner.nextLine();

                    ContaBancaria conta = new ContaBancaria(nome);
                    banco.criarConta(conta);

                    break;

                case 2:

                    banco.listarContas();

                    break;

                case 3:

                    System.out.print("Titular da conta: ");
                    String depositoNome = scanner.nextLine();

                    ContaBancaria contaDeposito =
                            banco.buscarConta(depositoNome);

                    if (contaDeposito != null) {

                        System.out.print("Valor do depósito: ");
                        double valor = scanner.nextDouble();

                        contaDeposito.depositar(valor);

                    } else {
                        System.out.println("Conta não encontrada.");
                    }

                    break;

                case 4:

                    System.out.print("Titular da conta: ");
                    String saqueNome = scanner.nextLine();

                    ContaBancaria contaSaque =
                            banco.buscarConta(saqueNome);

                    if (contaSaque != null) {

                        System.out.print("Valor do saque: ");
                        double valor = scanner.nextDouble();

                        contaSaque.sacar(valor);

                    } else {
                        System.out.println("Conta não encontrada.");
                    }

                    break;

                case 0:

                    System.out.println("Encerrando sistema...");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}