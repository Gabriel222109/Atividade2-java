package atividade2;

import java.util.Scanner;

public class Atividade2{
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        System.out.print("Nome do titular: ");
        String nome = teclado.nextLine();

        System.out.print("Saldo inicial: ");
        double valorInicial = teclado.nextDouble();
        teclado.nextLine();

        ContaBancaria conta = new ContaBancaria(nome, valorInicial);

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Depositar ");
            System.out.println("2 - Sacar ");
            System.out.println("3 - Transferir ");
            System.out.println("4 - Consultar saldo ");
            System.out.println("5 - Alterar titular ");
            System.out.println("6 - Extrato ");
            System.out.println("7 - Sair ");
            System.out.print("Opcao: ");
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
            
            case 1:
                System.out.print("Valor do deposito: ");
                double valor = teclado.nextDouble();
                conta.depositar(valor);
                break;
            
            case 2:
                System.out.print("Valor do saque: ");
                double saque = teclado.nextDouble();
                conta.sacar(saque);
                break;
                
            case 3:
                System.out.print("Valor da transferencia: ");
                double tranferencia = teclado.nextDouble();
                conta.transferir(tranferencia);
                break;
                
            case 4:
                conta.consultarSaldo();
                break;
            
            case 5:
                System.out.print("Novo nome: ");
                String novoNome = teclado.nextLine();
                conta.alterarTitular(novoNome);
                break;
                
            case 6:
                conta.mostrarExtrato();
                break;
            
                case 7:
                System.out.println("Programa encerrado!");
                break;
                
            default:
                System.out.println("Opcao invalida!");
            break;
            }
            
        } while (opcao != 7);

        teclado.close();
    }
}