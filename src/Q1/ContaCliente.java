package Q1;

public class ContaCliente{

    double din;

    public ContaCliente(double dinInicial){
        this.din = dinInicial;
}
    public void fazerSaque(double valor, CaixaEletronico caixa)
        throws ErroSaldo, ErroSemDinheiro {

        // ver o saldo que tenho na conta
    if (valor > din){
        throw new ErroSaldo("Você não tem esse dinheiro fofo, desiste");
}

    caixa.checarPagamento(valor);
    din = din - valor;

    try {
        caixa.pagarCliente(valor);
        System.out.println("EHHH!! Saque realizado com sucesso!");

    }catch (ErroSemDinheiro e){
        din = din + valor;
        throw e;
        }
}}