package Q4;

import java.util.ArrayList;

public class Biblioteca{

    ArrayList<Livro> livros = new ArrayList<>();

    int limite = 100;

    // isso aqui vai adicionar os livros no acervo
    public void adicionarLivro(Livro livro)
            throws AcervocheioException{

        if (livros.size() >= limite){
            throw new AcervocheioException("Que pena, o limite do acervo ta cheio");
        }

        livros.add(livro);
        System.out.println("Parabenssss! o seu Livro foi adicionado ao acervo");
    }

    public Livro buscarLivro(int id)
            throws NaoencontraException{

    for (Livro livro : livros){
        if (livro.id == id){

            return livro;
}}
        throw new NaoencontraException("Espera, nenhum livro foi encontrado com esse id, tente novamente fofo(a)");
    }

    // aqui estamos realizando o empréstimo
    public void emprestarLivro(int id)
            throws NaoencontraException,ErroemprestimoException{
        Livro livro = buscarLivro(id);

        // ver se o livro já está emprestado a outra pessoa
        if (livro.Emprestado){
            throw new ErroemprestimoException("Esse livro já está emprestado, procure outro");
    }
        livro.Emprestado = true;
        System.out.println(" O seu empréstimo foi feito! boa leitura.");
    }

    // aqui para devolver o livro
    public void devolverLivro(int id)
            throws NaoencontraException{
        Livro livro = buscarLivro(id);

        livro.Emprestado = false;
        System.out.println("O livro foi devolvido com sucesso bbr");
}
}