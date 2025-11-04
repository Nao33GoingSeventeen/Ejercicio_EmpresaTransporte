public class Viaje {
    // Atributos
    private static int contador = 1;
    private int codigo;
    private String destino;
    private Conductor conductor;
    private Vehiculo vehiculo;
    private double kilometros;

    // Constructor vacío
    public Viaje(){}

    // Constructor
    public Viaje(String destino, double kilometros){
        this.codigo = contador;
        // Incrementar el codigo de cada viaje automáticamente
        contador ++;
        this.destino = destino;
        this.conductor = null;
        this.vehiculo = null;
        this.kilometros = kilometros;        

    }

    // Métodos Getters y Setters
    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Viaje.contador = contador;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public double getKilometros() {
        return kilometros;
    }

    public void setKilometros(double kilometros) {
        this.kilometros = kilometros;
    }

    // Método para mostrar información
    @Override
        public String toString(){
            return "\n--- INFORMACIÓN DEL VIAJE ---" +
                    "\nCódigo: " + codigo +
                    "\nDestino: "+ destino +
                    "\nConductor asignado: " + conductor +
                    "\nVehículo asignado: " + vehiculo +
                    "\nDistancia del viaje: " + kilometros + " kilómetros";
        }

    
}
