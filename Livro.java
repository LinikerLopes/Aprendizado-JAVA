package GuimmyProject;

public class Livro {
    //atributos
    int id;
    String nome;
    String autor;
    int anoPublicacao;
    boolean disponivel;

    public Livro(String nome, String autor, int anoPublicacao) {
        this.nome = nome;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }

    //métodos

        //emprestar
    boolean emprestarLivro(){
        //aqui mudar estado de disponivel para false
        if(disponivel){
            disponivel = false;
            return true;
        }
        return false;
    }
        //devolver
    public void devolverLivro(){
        //aqui mudar estado de disponivel para true
        disponivel = true;
}
        //exibirInfo

    public void setId(int id) {
        this.id = id;
    }

    public void exibirInfo(){
        System.out.println("ID do Livro: " + id);
        System.out.println("Título do livro: " + nome);
        System.out.println("Autor do livro: " + autor);
        System.out.println("Ano de publicação do Livro: " + anoPublicacao);
        System.out.println("Disponivel: " + (disponivel ? "Sim" : "Não"));
    }

    //getters and setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }


    @Override
    public String toString() {
        return "ID: " + this.id + " | Nome: " + this.nome + " | Autor: " + this.autor + " | Ano: " + this.anoPublicacao;
    }



}
