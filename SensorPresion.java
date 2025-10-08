import java.util.Random;

public class SensorPresion extends Sensor{
    private double valorActual;
    public SensorPresion(String modelo, String fabricante, double consumoDeEnergia) {
        super(modelo, fabricante, consumoDeEnergia, "Pa");
        this.valorActual = 0.0;
    }

    @Override
    public double leerValor() {
        Random rnd =new Random();
        System.out.println("Leyendo valor de presión...");
        valorActual =  900.0+(1100.0-900.0)*rnd.nextDouble(); 
        return valorActual;
    }

    
}