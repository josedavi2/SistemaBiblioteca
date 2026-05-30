package biblioteca;

import java.util.ArrayList;


public class Usuario {
    private String nome;
    private int id;
    
    
    private ArrayList<Livro> livrosEmprestados;

    
    public Usuario(String nome, int id) {
        this.nome = nome;
        this.id = id;
        this.livrosEmprestados = new ArrayList<>();
    }

    // Métodos de acesso básicos [cite: 63]
    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public ArrayList<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }

    
    public void adicionarLivro(Livro livro) {
        this.livrosEmprestados.add(livro);
    }

    
    public void removerLivro(Livro livro) {
        this.livrosEmprestados.remove(livro);
    }
}