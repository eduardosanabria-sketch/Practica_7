import java.util.Random;

public class SensorAceleracion extends Sensor{
    private double valorEjeX;
    private double valorEjeY;
    private double valorEjeZ;
    private double valorActual;

    public SensorAceleracion(String modelo, String fabricante, double consumoDeEnergia) {
        super(modelo, fabricante, consumoDeEnergia, "m/s²");
        this.valorEjeX = 0.0;
        this.valorEjeY = 0.0;
        this.valorEjeZ = 0.0;
        this.valorActual = 0.0;
    }

    @Override
    public double leerValor() {
        
        Random rnd = new Random();
        System.out.println("Leyendo valores de aceleración...");
        valorEjeX = 1.0 + (10.0 - 1.0) * rnd.nextDouble(); 
        valorEjeY = 1.0 + (10.0 - 1.0) * rnd.nextDouble();
        valorEjeZ = 1.0 + (10.0 - 1.0) * rnd.nextDouble();
        System.out.println("Eje X: " + valorEjeX + "  Eje Y: " + valorEjeY + "  Eje Z: " + valorEjeZ );
        valorActual = Math.sqrt(valorEjeX * valorEjeX + valorEjeY * valorEjeY + valorEjeZ * valorEjeZ);
        return valorActual;
    }
}