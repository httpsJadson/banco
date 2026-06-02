import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== BEM-VINDO AO BANCO ===");
        System.out.print("Para abrir sua conta, informe o valor do depósito inicial: R$");
        double depositoInicial = scanner.nextDouble();

        ContaBanco conta = new ContaBanco(depositoInicial);
        int opcao = 0;
        System.out.println("\n==================================");
        System.out.println("        MENU INTERATIVO           ");
        System.out.println("==================================");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Consultar cheque especial");
        System.out.println("3. Depositar dinheiro");
        System.out.println("4. Sacar dinheiro");
        System.out.println("5. Pagar um boleto");
        System.out.println("6. Verificar uso do cheque especial");
        System.out.println("7. Sair");


        while (opcao != 7) {

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            System.out.println("----------------------------------");

            switch (opcao) {
                case 1:
                    conta.consultarSaldo();
                    break;
                case 2:
                    conta.consultarChequeEspecial();
                    break;
                case 3:
                    System.out.print("Digite o valor para depósito: R$");
                    double valorDeposito = scanner.nextDouble();
                    conta.depositar(valorDeposito);
                    System.out.println("----------------------------------");
                    break;
                case 4:
                    System.out.print("Digite o valor para saque: R$");
                    double valorSaque = scanner.nextDouble();
                    conta.sacar(valorSaque);
                    System.out.println("----------------------------------");
                    break;
                case 5:
                    System.out.print("Digite o valor do boleto: R$");
                    double valorBoleto = scanner.nextDouble();
                    System.out.println("----------------------------------");
                    conta.pagarBoleto(valorBoleto);
                    break;
                case 6:
                    conta.verificarUsoChequeEspecial();
                    System.out.println("----------------------------------");
                    break;
                case 7:
                    System.out.println("Encerrando o sistema. Obrigado por usar nosso banco!");
                    System.out.println("----------------------------------");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    System.out.println("----------------------------------");
            }
        }

        scanner.close();
    }
}