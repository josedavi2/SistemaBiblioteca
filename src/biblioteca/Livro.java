package biblioteca;


public class Livro {
    
    private String titulo;
    private String autor;
    private String genero;
    private int copiasDisponiveis;

    
    public Livro(String titulo, String autor, String genero, int copiasDisponiveis) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.copiasDisponiveis = copiasDisponiveis;
    }

    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getCopiasDisponiveis() {
        return copiasDisponiveis;
    }

    public void setCopiasDisponiveis(int copiasDisponiveis) {
        this.copiasDisponiveis = copiasDisponiveis;
    }
}