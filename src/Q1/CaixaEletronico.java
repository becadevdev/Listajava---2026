package Q1;

public class CaixaEletronico{

    // essa e a quantidade de notas de 10 reaixx
    int notas = 10;

    // Aqui vai ver se o caixa tem dinheiro pra pagar
    public void checarPagamento(double valor)
            throws ErroSemDinheiro{

    int preciso = (int) valor/10;
        if (preciso > notas){
            throw new ErroSemDinheiro("Entaõ.... o caixa não tem dinheiro suficiente, desculpe!");
}}
    //tira nota do caixa
    public void pagarCliente(double valor){

        int preciso = (int) valor / 10;
        notas = notas - preciso;
}}