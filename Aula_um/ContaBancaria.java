import java.util.Scanner;

public class ContaBancaria {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("*************************************\n");
        System.out.println("Digite o nome do titular da conta: ");
        System.out.println("\n*************************************\n");
        
        String nomeTitular = leitura.nextLine();

        System.out.println("*************************************\n");
        System.out.println("Selecione o tipo de conta: ");
        System.out.println("\n*************************************\n");

        System.out.println("1.  Conta Corrente\n2.  Conta Poupança\n");

        double saldoContaCorrente = 0.00;
        double saldoContaPoupanca = 0.00;
        double saldoConta = 0;

        String tipoConta = "Nenhuma";
        int selecaoConta = leitura.nextInt();

        if (selecaoConta == 1) {
            tipoConta = "Conta Corrente";
            saldoConta = saldoContaCorrente;
        }
        else if (selecaoConta == 2){
            tipoConta = "Conta Poupança";
            saldoConta = saldoContaPoupanca;
        }
        else
            System.out.println("Selecione um tipo válido");  
        
        
        System.out.println("\n**************************************");
        System.out.println("Dados iniciais do cliente: \n\n");
        System.out.println("Nome: " + nomeTitular);
        System.out.println("Tipo conta: " + tipoConta);
        System.out.println("Saldo inicial: " + saldoConta);

        System.out.println("\n**************************************\n\n");
        System.out.println("Operações\n\n");
        System.out.println("1.  Consultar saldos\n2.    Receber valor\n3.   Transferir valor\n4.    Sair\n\n");
        System.out.println("Digite a opção desejada:    ");
        int selecaoOperacao = leitura.nextInt();
        String operacaoSelecionada = "Nenhuma";

        while (selecaoOperacao != 4){
            switch (selecaoOperacao) {
                case 0:
                    System.out.println("\n**************************************\n\n");
                    System.out.println("Operações\n\n");
                    System.out.println("1.  Consultar saldos\n2.    Receber valor\n3.   Transferir valor\n4.    Sair\n\n");
                    System.out.println("Digite a opção desejada:    ");
                    selecaoOperacao = leitura.nextInt();
                    operacaoSelecionada = "Nenhuma";
                case 1:
                    operacaoSelecionada = "Consulta de saldo";
                    System.out.println("\nOpção selecionada: " + operacaoSelecionada);
                    System.out.println("\n**************************************\n");
                    System.out.println("Saldo atual:  " + saldoConta);
                    System.out.println("\n**************************************\n");
                    break;
                case 2:
                    operacaoSelecionada = "Receber valor";
                    System.out.println("Opção selecionada: " + operacaoSelecionada);
                    System.out.println("\n**************************************\n");
                    System.out.println("Informe o valor a receber: ");
                    double valorRecebido = leitura.nextDouble();
                    System.out.println("\nSaldo atualizado: " + (saldoConta + valorRecebido));
                    System.out.println("\n**************************************\n");
                    break;
                case 3:
                    operacaoSelecionada = "Transferir valor";
                    System.out.println("Opção selecionada: " + operacaoSelecionada);
                    System.out.println("\n**************************************\n");
                    System.out.println("Informe o valor que deseja transferir (Se deseja sair, digite 0): ");
                    double valorTransferido = leitura.nextDouble();
                    if (valorTransferido == 0)

                    System.out.println("\nSaldo atualizado: " + (saldoConta - valorTransferido));
                    System.out.println("\n**************************************\n");
                    break;
                default:
                    System.out.println("Selecione uma opção válida");
        }
    }

        


    }

}
