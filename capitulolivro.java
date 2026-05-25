public class capitulolivro {
    private int numero;
    private String titulo;

    public capitulolivro(int numero, String titulo) {
        this.numero = numero;
        this.titulo = titulo;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return "Capítulo " + numero + ": " + titulo;
    }
}