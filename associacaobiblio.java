

public class associacaobiblio {

    public static void main(String[] args) {

        autor autor1 = new autor("Machado de Assis", "Brasileiro");

        livro livro1 = new livro("Helena", autor1);

        capitulolivro cap1 = new capitulolivro(1, "Cap 1");
        capitulolivro cap2 = new capitulolivro(2, "Cap 2");

        livro1.adicionarCapitulo(cap1);
        livro1.adicionarCapitulo(cap2);

        biblioteca biblioteca = new biblioteca("Casa das Letras");

        biblioteca.adicionarLivro(livro1);

        biblioteca.listarLivros();
    }
}