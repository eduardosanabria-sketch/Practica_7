public abstract class Sensor extends DispositivoElectronico {
    protected String unidadMedida;
    protected boolean estaCalibrado;

    public Sensor(String modelo, String fabricante, double consumoDeEnergia, String unidadMedida) {
        super(modelo, fabricante, consumoDeEnergia);
        this.unidadMedida = unidadMedida;
        this.estaCalibrado = false;
    }
    public void calibrar() {
        if (!estaCalibrado) {
            estaCalibrado = true;
            System.out.println(modelo + " ha sido calibrado.");
        } else {
            System.out.println(modelo + " ya está calibrado.");
        }
    }

    public abstract double leerValor();


}
