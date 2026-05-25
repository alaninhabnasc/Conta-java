public class autor {
    private String nome;
    private String nacionalidade;

    public autor(String nome, String nacionalidade) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }

    public String getNome() {
        return nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    @Override
    public String toString() {
        return "Autor: " + nome + " | Nacionalidade: " + nacionalidade;
    }
}