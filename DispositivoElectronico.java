public class DispositivoElectronico {
    protected String modelo;
    protected String fabricante;
    protected double consumoDeEnergia; // en vatios
    protected boolean encendido;

    public DispositivoElectronico(String modelo, String fabricante, double consumoDeEnergia) {
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.consumoDeEnergia = consumoDeEnergia;
        this.encendido = false;
    }

    public void encender() {
        if (!encendido) {
            encendido = true;
            System.out.println(modelo + " está ahora encendido.");
        } else {
            System.out.println(modelo + " ya está encendido.");
        }
    }

    public void apagar() {
        if (encendido) {
            encendido = false;
            System.out.println(modelo + " está ahora apagado.");
        } else {
            System.out.println(modelo + " ya está apagado.");
        }
    }

    public String obtenerEstado(){
        return "Modelo: "+ modelo + " Fabricante: " + fabricante + " Consumo de Energía: " + consumoDeEnergia + "W Estado: " + (encendido ? "Encendido" : "Apagado");
    }
}
