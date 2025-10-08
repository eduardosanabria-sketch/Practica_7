import java.util.Random;

public class SensorTemperatura extends Sensor{
    private double valorActual;
    public SensorTemperatura(String modelo, String fabricante, double consumoDeEnergia) {
        super(modelo, fabricante, consumoDeEnergia, "C");
        this.valorActual = 0.0;
    }

    @Override
    public double leerValor() {
        Random rnd =new Random();
        System.out.println("Leyendo valor de temperatura...");
        valorActual =  20.0+(35.0-20.0)*rnd.nextDouble();
        return valorActual;
    }
}