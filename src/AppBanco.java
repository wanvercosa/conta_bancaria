import model.ContaBancaria;
import model.ListaContaBancaria;

import java.util.Locale;
import java.util.Scanner;

public class AppBanco {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        ListaContaBancaria lista = new ListaContaBancaria();

        int opcao = 0;
        do {

            exibirMenu();
            System.out.print("Escolha uma opção do Menu: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Conta: ");
                    String numConta = sc.nextLine();
                    System.out.print("Titular: ");
                    String titular = sc.nextLine();
                    System.out.print("Saldo: ");
                    double saldo = sc.nextDouble();
                    sc.nextLine();

                    lista.addContaBancaria(new ContaBancaria(numConta, titular, saldo));
                    break;
                case 2:
                    System.out.print("Conta de Busca: ");
                    String contaBusca = sc.nextLine();
                    lista.buscarConta(contaBusca);
                    break;
                case 3:
                    System.out.print("Conta para Deposito: ");
                    String contaDeposito = sc.nextLine();
                    System.out.print("Valor do Deposito: ");
                    double valorD = sc.nextDouble();
                    sc.nextLine();
                    lista.deposito(contaDeposito, valorD);
                    break;
                case 4:
                    System.out.print("Conta para Saque: ");
                    String contaSaque = sc.nextLine();
                    System.out.print("Valor do Saque: ");
                    double valorS = sc.nextDouble();
                    sc.nextLine();
                    lista.saque(contaSaque, valorS);
                    break;
                case 5:
                    lista.showLista_bancaria();
                    break;
                case 6:
                    System.out.println("Saindo...");
                    break;
            }

        } while (opcao != 6) ;


    }

    public static void exibirMenu(){
        System.out.println("\tMeu Banco");
        System.out.println("1. Cadastrar Nova Conta");
        System.out.println("2. Buscar uma Conta");
        System.out.println("3. Deposito");
        System.out.println("4. Saque");
        System.out.println("5. Listar Clientes");
        System.out.println("6. Sair Menu [s/n] ");
    }

}
