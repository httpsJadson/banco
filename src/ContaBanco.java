import java.util.Scanner;

class ContaBanco {
    private double saldo;
    private final double limiteChequeEspecial;

    public ContaBanco(double depositoInicial) {
        this.saldo = depositoInicial;

        if (depositoInicial <= 500.00) {
            this.limiteChequeEspecial = 50.00;
        } else {
            this.limiteChequeEspecial = depositoInicial * 0.50;
        }

        System.out.printf("Conta criada com sucesso! Saldo inicial: R$%.2f | Limite de Cheque Especial: R$%.2f\n",
                this.saldo, this.limiteChequeEspecial);
    }

    public void consultarSaldo() {
        System.out.printf("Seu saldo atual é: R$%.2f\n", this.saldo);
    }

    public void consultarChequeEspecial() {
        System.out.printf("Seu limite total de cheque especial é: R$%.2f\n", this.limiteChequeEspecial);
        if (saldo < 0) {
            System.out.printf("Limite disponível no momento: R$%.2f\n", (this.limiteChequeEspecial + this.saldo));
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.printf("Depósito de R$%.2f realizado com sucesso.\n", valor);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        processarSaidaDeDinheiro(valor, "Saque");
    }

    public void pagarBoleto(double valor) {
        processarSaidaDeDinheiro(valor, "Pagamento de boleto");
    }

    public void verificarUsoChequeEspecial() {
        if (this.saldo < 0) {
            System.out.printf("Atenção: Você ESTÁ usando o cheque especial. Valor utilizado: R$%.2f\n", Math.abs(this.saldo));
        } else {
            System.out.println("Você NÃO está usando o cheque especial no momento.");
        }
    }

    private void processarSaidaDeDinheiro(double valor, String tipoOperacao) {
        if (valor <= 0) {
            System.out.println("Valor inválido para a operação.");
            return;
        }

        double valorQueUsaraChequeEspecial = 0.0;
        double taxa = 0.0;

        // Verifica se a operação vai precisar usar o cheque especial
        if (this.saldo >= valor) {
            // Tem saldo suficiente, não usa cheque especial
            this.saldo -= valor;
            System.out.printf("%s de R$%.2f realizado com sucesso.\n", tipoOperacao, valor);
        } else {
            // Vai precisar usar o cheque especial
            if (this.saldo > 0) {
                // Usa o resto do saldo e o que faltar vai para o cheque especial
                valorQueUsaraChequeEspecial = valor - this.saldo;
            } else {
                // Saldo já está zerado ou negativo, todo o valor sai do cheque especial
                valorQueUsaraChequeEspecial = valor;
            }

            taxa = valorQueUsaraChequeEspecial * 0.20;
            double valorTotalDescontado = valor + taxa;

            // Verifica se tem limite disponível (saldo atual + limite tem que cobrir o valor + taxa)
            if (this.saldo - valorTotalDescontado >= -this.limiteChequeEspecial) {
                this.saldo -= valorTotalDescontado;
                System.out.printf("%s de R$%.2f realizado com sucesso.\n", tipoOperacao, valor);
                System.out.printf("Aviso: Uso de cheque especial. Taxa de 20%% (R$%.2f) cobrada.\n", taxa);
            } else {
                System.out.println("Operação negada! Saldo e limite de cheque especial insuficientes para cobrir o valor mais as taxas.");
            }
        }
    }
}