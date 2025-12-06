package br.com.alura.aula01.modelofilme.modelomain;

public class Filme {
    private String nome;
    private int anoDeLancamento;
    private boolean incluidoNoPlano;
    private double somaAvalicoes;
    private int totalAvaliacoes;
    private int duracaoEmMinutos;

    public int getTotalAvaliacoes() {
        return totalAvaliacoes;

    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void exibeFichaTecnica(){
        System.out.println("Nome do filme: " + nome);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println();
    }

    public void avalia(double nota){
        somaAvalicoes += nota;
        totalAvaliacoes++;
    }

    public double pegaMedia(){
        double pegaMedia = somaAvalicoes / totalAvaliacoes;
        return pegaMedia;
    }
}
