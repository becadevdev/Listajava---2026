package Q2;

public class Main{

    public static void main(String[] args){

        SensorTemperatura sensor = new SensorTemperatura();
        Estufa estufa = new Estufa();

        try {
            double temperatura = sensor.lerTemperatura();
            estufa.controlarTemperatura(temperatura);

        } catch (LeituraInconsistente e){
            System.out.println("Ixi, deu rro no sensor: " + e.getMessage());

        } catch (FalhaAtuador e){
            System.out.println("Cara, deu erro no ventilador: " + e.getMessage());

        } finally{
            System.out.println("Log atualizado com sucessoooo!!");
        }
    }
}