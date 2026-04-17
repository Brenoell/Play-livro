package br.com.fiap.encapsulamento.tests;

import br.com.fiap.encapsulamento.models.ContaBancaria;

import java.util.Scanner;

public class TesteContaBancaria {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        Scanner leitorTexto = new Scanner(System.in);

        ContaBancaria conta = new ContaBancaria("10000", "oiii");


        System.out.println("Defina seu deposito: ");
        conta.depositar(leitor.nextDouble());

        System.out.println("o quanto você quer sacar?");
        conta.sacar(leitor.nextDouble());

        System.out.println("Saldo atual: "+ conta.getSaldo());
        System.out.println("Número titular: "+ conta.getTitular());
        System.out.println("Npumero da conta: "+ conta.getNumeroConta());

    }
}
