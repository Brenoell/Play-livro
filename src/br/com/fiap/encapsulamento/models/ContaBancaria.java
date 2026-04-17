package br.com.fiap.encapsulamento.models;

public class ContaBancaria {
    private String numeroConta;
    private double saldo ;
    private String titular;

    public ContaBancaria(String numeroConta, String titular){
        this.numeroConta = numeroConta;
        this.titular = titular;
    }



    public String getNumeroConta(){
        return numeroConta;
    }

    public double getSaldo(){
        return saldo;
    }

    public String getTitular(){
        return titular;
    }

    public void setTitular(String titular){
        this.titular = titular;
    }


    public void sacar(double valor){
        if (valor>saldo || valor<=0) {
            System.out.println("Valor insuficiente.");
        }
        else if (valor<saldo){
            saldo -= valor;
            System.out.println("O valor "+ valor + "R$ foi sacado a sua conta!");
            }
    }

    public void depositar(double valor){
        saldo =+ valor;
        System.out.println("O valor "+ valor + "R$ foi adicionando a sua conta!");
    }


}
