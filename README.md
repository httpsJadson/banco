# Banco - Projeto Java

Este projeto é um mini sistema bancário em Java que simula a criação de uma conta, consulta de saldo, uso de cheque especial, depósitos, saques e pagamento de boleto.

## Estrutura do projeto

- `src/Main.java` - Classe principal que inicia a aplicação e exibe o menu interativo.
- `src/ContaBanco.java` - Classe que representa a conta bancária e implementa a lógica de depósito, saque, pagamento de boleto e cheque especial.

## Como funciona

1. Ao executar o programa, o usuário é convidado a informar o valor do depósito inicial.
2. A conta é criada com esse saldo e o limite de cheque especial é calculado:
   - Se o depósito inicial for menor ou igual a `R$500,00`, o limite será `R$50,00`.
   - Se for maior, o limite será `50%` do valor depositado.
3. Em seguida, o programa exibe um menu onde o usuário pode:
   - Consultar saldo
   - Consultar limite de cheque especial
   - Fazer depósitos
   - Realizar saques
   - Pagar boletos
   - Verificar se está usando cheque especial
   - Sair do sistema
4. Para saques e pagamentos de boletos, se o saldo não for suficiente, o sistema usa o cheque especial automaticamente e aplica uma taxa de `20%` sobre o valor que precisar ser coberto pelo limite.

## Requisitos

- Java JDK instalado (versão 8 ou superior).
- Ferramentas de linha de comando como `javac` e `java` disponíveis no `PATH`.

## Como compilar

Abra um terminal na pasta do projeto (`/home/jadson/Documents/Java_Projects/banco`) e execute:

```bash
javac -d out src/*.java
```

Isso compilará as classes e colocará os arquivos `.class` na pasta `out`.

## Como executar

Ainda na pasta do projeto, execute:

```bash
java -cp out Main
```

O programa iniciará e você poderá interagir com o menu pelo terminal.

## Exemplos de uso

- Se você depositar `R$200,00` ao abrir a conta, o limite de cheque especial será `R$50,00`.
- Se tentar sacar `R$250,00`, o programa descontará `R$200,00` do saldo e `R$50,00` do cheque especial com uma taxa de `20%` sobre os `R$50,00` utilizados.

## Observações

- O programa aceita apenas valores positivos para depósito, saque e boleto.
- Operações que excedam o saldo e o limite do cheque especial são recusadas.
- O uso do cheque especial é informado ao usuário quando o saldo fica negativo.
