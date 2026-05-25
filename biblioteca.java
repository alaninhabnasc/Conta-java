// biblioteca.java

import java.util.ArrayList;

public class biblioteca {

    private String nome;
    private ArrayList<livro> livros;

    public biblioteca(String nome) {
        this.nome = nome;
        this.livros = new ArrayList<>();
    }

    public void adicionarLivro(livro livro) {
        livros.add(livro);
    }

    public void listarLivros() {

        System.out.println("Biblioteca: " + nome);
        System.out.println("Responsáveis: Alana e Cibelly");

        for (livro l : livros) {

            System.out.println("\nLivro: " + l.getTitulo());
            System.out.println("Autor: " + l.getAutor().getNome());

            for (capitulolivro c : l.getCapitulos()) {
                System.out.println("Capítulo " + c.getNumero() + ": " + c.getTitulo());
            }
        }
    }
}