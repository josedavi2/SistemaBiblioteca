package biblioteca;

public class Biblioteca {
    
    private Livro[] livros;
    private Usuario[] usuarios;
    private int contadorLivros;
    private int contadorUsuarios;

    
    public Biblioteca() {
        this.livros = new Livro[100];
        this.usuarios = new Usuario[100];
        this.contadorLivros = 0;
        this.contadorUsuarios = 0;
    }

    
    public void cadastrarLivro(Livro livro) {
        if (contadorLivros < livros.length) {
            livros[contadorLivros] = livro;
            contadorLivros++;
            System.out.println("Livro '" + livro.getTitulo() + "' cadastrado com sucesso!");
        } else {
            System.out.println("Erro: Limite de armazenamento de livros atingido.");
        }
    }

    
    public void cadastrarUsuario(Usuario usuario) {
        if (contadorUsuarios < usuarios.length) {
            usuarios[contadorUsuarios] = usuario;
            contadorUsuarios++;
            System.out.println("Usuário '" + usuario.getNome() + "' cadastrado com sucesso!");
        } else {
            System.out.println("Erro: Limite de armazenamento de usuários atingido.");
        }
    }

    
    public void realizarEmprestimo(int idUsuario, String tituloLivro) {
        Usuario usuario = buscarUsuario(idUsuario);
        Livro livro = buscarLivro(tituloLivro);

        
        if (usuario == null) {
            System.out.println("Erro: Usuário não encontrado.");
            return;
        }
        if (livro == null) {
            System.out.println("Erro: Livro não catalogado.");
            return;
        }

        // Verifica se há cópias físicas disponíveis para empréstimo [cite: 14, 67]
        if (livro.getCopiasDisponiveis() > 0) {
            livro.setCopiasDisponiveis(livro.getCopiasDisponiveis() - 1); // Deduz uma cópia do acervo
            usuario.adicionarLivro(livro); // Vincula o livro ao ArrayList do usuário [cite: 34, 64]
            System.out.println("Empréstimo realizado! Devolução prevista em 14 dias."); // [cite: 15]
        } else {
            System.out.println("Erro: Não há cópias disponíveis de '" + livro.getTitulo() + "' no momento.");
        }
    }

    
    public void realizarDevolucao(int idUsuario, String tituloLivro) {
        Usuario usuario = buscarUsuario(idUsuario);
        Livro livro = buscarLivro(tituloLivro);

        if (usuario != null && livro != null && usuario.getLivrosEmprestados().contains(livro)) {
            livro.setCopiasDisponiveis(livro.getCopiasDisponiveis() + 1);
            usuario.removerLivro(livro);
            System.out.println("Devolução concluída com sucesso!");
        } else {
            System.out.println("Erro: Dados incompatíveis ou o usuário não possui este empréstimo ativo.");
        }
    }

    
    public void consultarLivrosDisponiveis() {
        System.out.println("\n--- LIVROS DISPONÍVEIS ---");
        boolean encontrou = false;
        for (int i = 0; i < contadorLivros; i++) {
            if (livros[i].getCopiasDisponiveis() > 0) {
                System.out.println("- " + livros[i].getTitulo() + " (" + livros[i].getAutor() + ") | Gênero: " + livros[i].getGenero() + " | Disponíveis: " + livros[i].getCopiasDisponiveis());
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum livro disponível no momento.");
    }

    
    public void consultarLivrosEmprestados() {
        System.out.println("\n--- RELATÓRIO DE LIVROS EMPRESTADOS ---");
        boolean encontrou = false;
        for (int i = 0; i < contadorUsuarios; i++) {
            for (Livro l : usuarios[i].getLivrosEmprestados()) {
                System.out.println("- Livro: '" + l.getTitulo() + "' está com o usuário: " + usuarios[i].getNome() + " (ID: " + usuarios[i].getId() + ")");
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Não há livros emprestados no momento.");
    }

    public void consultarUsuariosComEmprestimos() {
        System.out.println("\n--- USUÁRIOS COM EMPRÉSTIMOS ATIVOS ---");
        boolean encontrou = false;
        for (int i = 0; i < contadorUsuarios; i++) {
            if (!usuarios[i].getLivrosEmprestados().isEmpty()) {
                System.out.println("- Usuário: " + usuarios[i].getNome() + " | ID: " + usuarios[i].getId() + " | Total de Livros: " + usuarios[i].getLivrosEmprestados().size());
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum usuário possui livros emprestados.");
    }

    private Usuario buscarUsuario(int id) {
        for (int i = 0; i < contadorUsuarios; i++) {
            if (usuarios[i].getId() == id) {
                return usuarios[i];
            }
        }
        return null;
    }

    private Livro buscarLivro(String titulo) {
        for (int i = 0; i < contadorLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }
}