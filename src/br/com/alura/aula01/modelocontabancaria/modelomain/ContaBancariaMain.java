package br.com.alura.aula01.modelocontabancaria.modelomain;

import br.com.alura.aula01.modelocontabancaria.ContaBancaria;

public class ContaBancariaMain {
    public static void main(String[] args) {
        ContaBancaria conta1 =new ContaBancaria();

        conta1.banco = "Itau";
        conta1.titular = "Alfredo Junior";
        conta1.setNumeroAgencia(0001);
        conta1.setSaldo(1000);

        conta1.exibirInformacoes();
    }


}
