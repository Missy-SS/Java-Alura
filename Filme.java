

public class Filme {
    String nome;
    int anoDeLancamento;
    boolean incluidoNoPlano;
    double avaliacao;
    private double somaDasAvaliacoes;
    private int totalDeAvaliacoes;
    int duracaoEmMinutos;

        void exibeFichaTecnica() {
            System.out.println("Nome do filme: " + nome);
            System.out.println("Ano de lançamento: " + anoDeLancamento);
        }
        void avalia(double nota) {
            somaDasAvaliacoes += nota;
            totalDeAvaliacoes++;
        }

        double pegaMedia(){
            double media = somaDasAvaliacoes / totalDeAvaliacoes;
            return media;
        }
}
