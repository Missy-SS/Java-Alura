package br.com.alura.screenmatch.modelos;

public class Filme {
    public String nome;
    int anoDeLancamento;
    public boolean incluidoNoPlano;
    public double avaliacao;
    private double somaDasAvaliacoes;
    private int totalDeAvaliacoes;
    public int duracaoEmMinutos;

    public int getTotalDeAvaliacoes() {
        return totalDeAvaliacoes;
    }

        public void exibeFichaTecnica() {
            System.out.println("Nome do filme: " + nome);
            System.out.println("Ano de lançamento: " + anoDeLancamento);
        }
        public void avalia(double nota) {
            somaDasAvaliacoes += nota;
            totalDeAvaliacoes++;
        }

        public double pegaMedia(){
            double media = somaDasAvaliacoes / totalDeAvaliacoes;
            return media;
        }
}
