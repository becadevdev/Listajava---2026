package Q4;

public class Livro{

    int id;
    String titulo;
    String autor;
    boolean Emprestado;

    public Livro(int id,String titulo, String autor){

        this.id = id;
        this.titulo = titulo;
        this.autor = autor;

        // aqui o livro vai começar disponível
        this.Emprestado = false;
    }
}