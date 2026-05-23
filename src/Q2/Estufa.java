package Q2;

public class Estufa{

    public void controlarTemperatura(double temp)
        throws FalhaAtuador{

        if (temp > 30){
        boolean ventiladorFuncionando = false;

        if (!ventiladorFuncionando){
                throw new FalhaAtuador("Ventilador não respondeu, aguarde querido<3");
}
            System.out.println("Ventilador ligadoooooo!!");
}
        else if (temp < 18){
            System.out.println("Aquecedor ligado!");
    }else{
            System.out.println("Temperatura normal. rlx agora");
        }
}}