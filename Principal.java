
public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.nome = "Doomsday";
        meuFilme.anoDeLancamento = 2026;
        meuFilme.duracaoEmMinutos = 150;

        meuFilme.exibeFichaTecnica();
    }
}
