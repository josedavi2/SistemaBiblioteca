package biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner teclado = new Scanner(System.in);
        int opcao = 0;


        while (opcao != 7) {
            System.out.println("\n=============================================");
            System.out.println("     SISTEMA DE GERENCIAMENTO DE BIBLIOTECA   ");
            System.out.println("=============================================");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Cadastrar Usuário");
            System.out.println("3. Realizar Empréstimo");
            System.out.println("4. Realizar Devolução");
            System.out.println("5. Consultar Livros Disponíveis");
            System.out.println("6. Consultar Relatórios do Sistema");
            System.out.println("7. Sair do Sistema");
            System.out.print("Escolha uma opção: ");
            
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o título do livro: ");
                    String titulo = teclado.nextLine();
                    System.out.print("Digite o autor do livro: ");
                    String autor = teclado.nextLine();
                    System.out.print("Digite o gênero do livro: ");
                    String genero = teclado.nextLine();
                    System.out.print("Digite a quantidade de cópias: ");
                    int copias = teclado.nextInt();
                    
                    Livro novoLivro = new Livro(titulo, autor, genero, copias);
                    biblioteca.cadastrarLivro(novoLivro);
                    break;

                case 2:
                    System.out.print("Digite o nome do usuário: ");
                    String nome = teclado.nextLine();
                    System.out.print("Digite o ID de identificação: ");
                    int id = teclado.nextInt();
                    
                    Usuario novoUsuario = new Usuario(nome, id);
                    biblioteca.cadastrarUsuario(novoUsuario);
                    break;

                case 3:
                    System.out.print("Informe o ID do usuário: ");
                    int idEmp = teclado.nextInt();
                    teclado.nextLine();
                    System.out.print("Informe o título exato do livro: ");
                    String titEmp = teclado.nextLine();
                    
                    biblioteca.realizarEmprestimo(idEmp, titEmp);
                    break;

                case 4:
                    System.out.print("Informe o ID do usuário: ");
                    int idDev = teclado.nextInt();
                    teclado.nextLine();
                    System.out.print("Informe o título exato do livro: ");
                    String titDev = teclado.nextLine();
                    
                    biblioteca.realizarDevolucao(idDev, titDev);
                    break;

                case 5:
                    biblioteca.consultarLivrosDisponiveis();
                    break;

                case 6:
                    biblioteca.consultarLivrosEmprestados();
                    biblioteca.consultarUsuariosComEmprestimos();
                    break;

                case 7:
                    System.out.println("Encerrando a sessão do sistema de gerenciamento. Até logo!");
                    break;

                default:
                    System.out.println("Aviso: Opção inválida! Escolha um número de 1 a 7.");
                    break;
            }
        }
        teclado.close();
    }
}