package br.com.alura.aula01.modelofilme;

import br.com.alura.aula01.modelofilme.modelomain.Filme;

public class MainFilme {
    public static void main(String[] args) {
        Filme filme1 = new Filme();
        filme1.setNome("O poderoso chefão");
        filme1.setAnoDeLancamento(1978);
        filme1.setDuracaoEmMinutos(120);

        filme1.exibeFichaTecnica();
        filme1.avalia(8);
        filme1.avalia(5);
        filme1.avalia(10);
        System.out.println("Total de avalicações: " + filme1.getTotalAvaliacoes());
        System.out.println("Média das avaliações: " + filme1.pegaMedia());
    }
}
