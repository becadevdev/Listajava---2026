package Q2;

public class SensorTemperatura{

    public double lerTemperatura()
        throws LeituraInconsistente{

    double temperatura = 989;

        if(temperatura > 60 || temperatura < -20){
            throw new LeituraInconsistente("Sensor enviou uma temperatura impossível!");
}
        return temperatura;
    }
}