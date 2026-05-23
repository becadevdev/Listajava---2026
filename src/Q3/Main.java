package Q3;

public class Main{

    public static void main(String[] args){

        Usuario usuario = new Usuario();
        Patinete patinete = new Patinete();

        Aluguel sistema = new Aluguel();

    try{
        sistema.Aluguel(usuario, patinete);

    }catch (BateriafracaException e){
        System.out.println( "Deu erro infelizmente " + e.getMessage());

    }catch (VeiculocupadoException e){
        System.out.println( "Deu erro, aguarde um pouco... " + e.getMessage());
}}
}