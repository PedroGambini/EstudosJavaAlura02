package br.com.alura.aula01.modelocontabancaria;

public class ContaBancaria {
    public String banco;
    public String titular;
    private int numeroAgencia;
    private double saldo;

    public void setNumeroAgencia(int numeroAgencia) {
        this.numeroAgencia = numeroAgencia;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void exibirInformacoes(){
        System.out.println("Banco: "+ banco);
        System.out.println("Titular: " + titular);
    }
}
