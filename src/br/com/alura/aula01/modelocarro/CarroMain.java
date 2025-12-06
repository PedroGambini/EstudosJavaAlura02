package br.com.alura.aula01.modelocarro;

public class CarroMain {
    public static void main(String[] args) {
        Carro carro1 = new Carro();

        carro1.marca = "Porsche";
        carro1.modelo = "Cayenne";
        carro1.ano = 2017;
        carro1.preco = 300000;

        carro1.exibirFichaTecnica();
    }
}
