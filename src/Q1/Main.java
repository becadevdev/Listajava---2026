package Q1;

public class Main{

    public static void main(String[] args){

        ContaCliente conta = new ContaCliente(890);
        CaixaEletronico caixa = new CaixaEletronico();

        try {
            conta.fazerSaque(100, caixa);
        } catch (Exception e){
            System.out.println("Erro: " + e.getMessage());
}
        System.out.println("Saldo final: " + conta.din);
    }}

// primeiro vemos se deu tudo certo, ai depois mudamos o saldo do cliente