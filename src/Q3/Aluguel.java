package Q3;

public class Aluguel{

    public void Aluguel(Usuario usuario,Patinete patinete)
            throws BateriafracaException,
            VeiculocupadoException{

    // aqui ta vendo se a bateria ta carregada ou nao
        if (patinete.bateria < 20){
            throw new BateriafracaException("Que pena, o patinete ta com pouca bateria querido");
        }
    //  aqui e pra ver se ta usando o patinete
        if (patinete.usando || usuario.viagemaberta){
            throw new VeiculocupadoException( "Nao deu certo, esse patinete esta sendo usado, aguarde!");
}
        patinete.usando = true;

    // aqui so cobra se tiver tudo certo pra usar o pati
    iniciarCobranca();
    System.out.println("O patinete pode ser usado!! bom passeio!!!!!");
}
    public void iniciarCobranca(){
        System.out.println( "O cronômetro de cobrança foi iniciado agora, tchau tchau");
    }
}