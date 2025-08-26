package GuimmyProject;

public class Usuario extends Pessoa{
    //info usuario
    private Livro[] livrosEmprestados;
    private int qtdEmprestados;

    public Usuario(String nome) {
        super(nome);
        this.livrosEmprestados = new Livro[5]; // pode pegar até 5 livros
        this.qtdEmprestados = 0;
    }

    // Pegar livro emprestado
    public void pegarEmprestado(Livro livro) {
        if (qtdEmprestados < livrosEmprestados.length && livro.emprestarLivro()) {
            livrosEmprestados[qtdEmprestados] = livro;
            qtdEmprestados++;
            System.out.println(getNome() + " pegou emprestado: " + livro.getNome());
        } else {
            System.out.println("Não foi possível emprestar o livro.");
        }
    }

    // Devolver livro
    public void devolverLivro(String titulo) {
        for (int i = 0; i < qtdEmprestados; i++) {
            if (livrosEmprestados[i].getNome().equalsIgnoreCase(titulo)) {
                livrosEmprestados[i].devolverLivro();
                System.out.println(getNome() + " devolveu: " + livrosEmprestados[i].getNome());
                // reorganiza array
                for (int j = i; j < qtdEmprestados - 1; j++) {
                    livrosEmprestados[j] = livrosEmprestados[j + 1];
                }
                livrosEmprestados[qtdEmprestados - 1] = null;
                qtdEmprestados--;
                return;
            }
        }
        System.out.println("Esse livro não está na lista de empréstimos de " + getNome());
    }

    // Exibir informações do usuário
    public void exibirInfo() {
        System.out.println("Usuário: " + getNome());
        System.out.println("Livros emprestados:");
        for (int i = 0; i < qtdEmprestados; i++) {
            System.out.println(" - " + livrosEmprestados[i].getNome());
        }
    }
}
