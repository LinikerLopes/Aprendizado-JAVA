package GuimmyProject;

public class Biblioteca {

    private Livro[] livros;
    private int qtdLivros;
    private String[] historicoEmprestimos;
    private int qtdHistorico;

    public Biblioteca() {
        livros = new Livro[2]; // array para armazenar livros
        qtdLivros = 0;
    }

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        historicoEmprestimos = new String[50]; // até 50 registros
        qtdLivros = 0;
        qtdHistorico = 0;
    }

    // CREATE
    public void adicionarLivro(Livro livro) {
        if (qtdLivros < livros.length) {
            livros[qtdLivros] = livro;
            qtdLivros++;
            System.out.println("Livro adicionado com sucesso!");
        } else {
            System.out.println("Biblioteca cheia! Não é possível adicionar mais livros.");
        }
    }

    // READ
    public void mostrarLivros() {
        if (qtdLivros == 0) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        System.out.println("\n=== Lista de Livros ===");
        for (int i = 0; i < qtdLivros; i++) {
            System.out.println((i + 1) + " - " + livros[i]);
        }
    }

    public Livro buscarLivro(String titulo) {
        for (int i = 0; i < qtdLivros; i++) {
            if (livros[i].getNome().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }
        public void listarHistorico() {
            System.out.println("\n=== Histórico de Empréstimos ===");
            for (int i = 0; i < qtdHistorico; i++) {
                System.out.println((i + 1) + " - " + historicoEmprestimos[i]);
            }
        }

    public void registrarEmprestimo(Usuario usuario, String titulo) {
        Livro livro = buscarLivro(titulo);
        if (livro != null && livro.isDisponivel()) {
            usuario.pegarEmprestado(livro);
            historicoEmprestimos[qtdHistorico] = usuario.getNome() + " pegou: " + livro.getNome();
            qtdHistorico++;
        } else {
            System.out.println("Livro não encontrado ou indisponível.");
        }
    }


}


   /*
    String[] listaDeLivros = new String[3];
    String[] historicoEmprestimos = new String[3];
   */


