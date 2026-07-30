package atividade2;

import java.util.ArrayList;

public class ContaBancaria {

    // Atributos
    String titular;
    double saldo;
    ArrayList<String> extrato = new ArrayList<>();

    // Construtor
    public ContaBancaria(String nome, double valorInicial) {
        titular = nome;
        saldo = valorInicial;
    }

    //1 Depositar
    public void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            extrato.add("Deposito: + R$ " + valor);
            System.out.println("Deposito realizado!");
        } else {
            System.out.println("Valor invalido!");
        }
    }

    // 2 Sacar
    public void sacar(double valor) {
        if (valor > saldo) {
            System.out.println("Saldo insuficiente!");
        } else if (valor <= 0) {
            System.out.println("Valor invalido!");
        } else {
            saldo = saldo - valor;
            extrato.add("Saque: - R$ " + valor);
            System.out.println("Saque realizado!");
        }
    }

    // 3 Transferir
    public void transferir(double valor) {
        if (valor > saldo) {
            System.out.println("Saldo insuficiente!");
        } else if (valor <= 0) {
            System.out.println("Valor invalido!");
        } else {
            saldo = saldo - valor;
            extrato.add("Transferencia: - R$ " + valor);
            System.out.println("Transferencia realizada!");
        }
    }

    // 4 Consultar saldo
    public void consultarSaldo() {
        System.out.printf("Saldo atual: R$ %.2f\n", saldo);
    }

    // 5 Alterar titular
    public void alterarTitular(String novoNome) {
        titular = novoNome;
        System.out.println("Titular alterado para: " + titular);
    }

    // 6 Extrato
    public void mostrarExtrato() {
        System.out.println("\n--- EXTRATO ---");
        System.out.println("Titular: " + titular);

        if (extrato.isEmpty()) {
            System.out.println("Nenhuma operacao realizada.");
        } else {
            for (String op : extrato) {
                System.out.println(op);
            }
        }

        System.out.printf("Saldo: R$ %.2f\n", saldo);
        System.out.println("---------------");
    }
}