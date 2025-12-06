package br.com.alura.aula01.modelocarro;

public class Carro {
    String marca;
    String modelo;
    int ano;
    double preco;

    void exibirFichaTecnica(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Preço: " + preco);
    }
}
