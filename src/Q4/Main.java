package Q4;

public class Main{

    public static void main(String[] args){

        Biblioteca biblioteca = new Biblioteca();

        try {
            Livro livro1 = new Livro(1, "Verity", "Collen Houve");
            biblioteca.adicionarLivro(livro1);

        } catch (AcervocheioException e){
            System.out.println("Deu erro " + e.getMessage());
        }

        try{
            biblioteca.emprestarLivro(1);
        } catch (NaoencontraException e){

            System.out.println("Erro: " + e.getMessage());
        } catch (ErroemprestimoException e) {
            System.out.println("Erro: " + e.getMessage());

        } finally {
            System.out.println("Byeeee, a sua sessão de atendimento foi finalizada.");
        }

        try {
            biblioteca.emprestarLivro(1);

        } catch (NaoencontraException e){
            System.out.println("Deu erro" + e.getMessage());

        } catch (ErroemprestimoException e){
            System.out.println("Deu erro " + e.getMessage());

        } finally{
            System.out.println("Tchauuuu seu atendimento foi finalizado.");
    }
        try{
            biblioteca.buscarLivro(99);

        } catch (NaoencontraException e){
            System.out.println("Ixi, deu erro: " + e.getMessage());
        }
    }
}