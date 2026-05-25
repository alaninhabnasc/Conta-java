import java.util.ArrayList;

public class livro {
    private String titulo;
    private autor autor; 
    private ArrayList<capitulolivro> capitulos; 

    public livro(String titulo, autor autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.capitulos = new ArrayList<>();
    }

    public void adicionarCapitulo(capitulolivro capitulo) {
        capitulos.add(capitulo);
    }

    public String getTitulo() {
        return titulo;
    }

    public autor getAutor() {
        return autor;
    }

    public ArrayList<capitulolivro> getCapitulos() {
        return capitulos;
    }

    @Override
    public String toString() {
        String texto = "Livro: " + titulo + "\n";
        texto += autor + "\n";
        texto += "Capítulos:\n";

        for (capitulolivro c : capitulos) {
            texto += "- " + c + "\n";
        }

        return texto;
    }
}