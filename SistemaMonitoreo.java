
import java.util.ArrayList;

public class SistemaMonitoreo {
    public static void main(String[] args) {
       ArrayList<Sensor> sensores = new ArrayList<>();
       sensores.add(new SensorTemperatura("TMP1", "Sensores Inc.", 0.5));
       sensores.add(new SensorTemperatura("TMP2", "Sensores Inc.", 0.8));
       sensores.add(new SensorPresion("PRS1", "Presionadores S.A.", 1.2));
       sensores.add(new SensorPresion("PRS2", "Presionadores S.A.", 2.6));
       sensores.add(new SensorAceleracion("ACC1", "Acelerometros Ltda.", 1.5));
       sensores.add(new SensorAceleracion("ACC2", "Acelerometros Ltda.", 3.0));

       for(Sensor sensor : sensores){
           sensor.encender();
           sensor.calibrar();
           double valor=sensor.leerValor();
           System.out.println("Valor leído: " + valor + " " + sensor.unidadMedida);
           String estado = sensor.obtenerEstado();
           System.out.println("Estado del sensor: " + estado);
           System.out.println("---------------------------");
       }
    }

}