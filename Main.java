package GuimmyProject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dados dados = new Dados();
        dados.saudacao();
        System.out.print("Digite seu nome: ");
        String nomeUser = sc.nextLine();
        Usuario usuario = new Usuario(nomeUser);
        Biblioteca biblioteca = new Biblioteca();

        int opcao;
        do {
            System.out.println("==============================");
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Cadastro de livro");
            System.out.println("2 - Alugar livro");
            System.out.println("3 - Devolver livro");
            System.out.println("4 - Lista de livros");
            System.out.println("5 - Historico");
            System.out.println("6 - Sair");
            System.out.print("Digite o número correspondente: ");
            opcao = sc.nextInt();
            System.out.println();

           /* switch(opcao){
                case 1:
                    System.out.println("Digite o id:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome do livro: ");
                    String nome = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Ano: ");
                    int anoPublicacao = sc.nextInt();
                    sc.nextLine();

                    Livro livro = new Livro(nome, autor, anoPublicacao);
                    biblioteca.adicionarLivro(livro);
                    break;

                case 2:
                    System.out.print("Digite o título do livro para emprestar: ");
                    String titulo = sc.nextLine();
                    biblioteca.registrarEmprestimo(usuario, titulo);
                    break;

                case 3:
                    System.out.print("Digite o título do livro para devolver: ");
                    titulo = sc.nextLine();
                    usuario.devolverLivro(titulo);

                    break;

                case 4:
                    biblioteca.mostrarLivros();
                    break;

                case 5:
                    biblioteca.listarHistorico();
                    break;
                case 6:
                    System.out.println("Obrigado por utilizar nossos serviços.");
                    System.out.println("Ate a próxima!");
                    System.out.println("Livraria do Guimmy");
                    break;
                default:
                    System.out.println("Opção inválida");
            }*/





            if (opcao == 1) {
                System.out.println("Digite o id:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome do livro: ");
                    String nome = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Ano: ");
                    int anoPublicacao = sc.nextInt();
                    sc.nextLine();

                    Livro livro = new Livro(nome, autor, anoPublicacao);
                    biblioteca.adicionarLivro(livro);
            } else if (opcao == 2) {
                System.out.print("Digite o título do livro para emprestar: ");
                    String titulo = sc.nextLine();
                    biblioteca.registrarEmprestimo(usuario, titulo);
            }
            else if (opcao == 3) {
                System.out.print("Digite o título do livro para devolver: ");
                    String titulo = sc.nextLine();
                    usuario.devolverLivro(titulo);
            }
            else if (opcao == 4) {
              biblioteca.mostrarLivros();
            }
            else if (opcao == 5) {
                biblioteca.listarHistorico();
            } else if (opcao == 6) {
                System.out.println("Obrigado por utilizar nossos serviços.");
                    System.out.println("Ate a próxima!");
                    System.out.println("Livraria do Guimmy");
            } else {
                System.out.println("Opção inválida. Por favor digitar uma opção válida");
            }

       /* Livro livro = new Livro();

        livro.nome = "HP";
        livro.autor = "JK";
        livro.anoPublicacao = 2000;

       livro.exibirInfo();*/
        } while (opcao != 6) ;
    }
}