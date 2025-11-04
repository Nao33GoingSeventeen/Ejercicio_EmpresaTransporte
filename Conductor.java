public class Conductor {
    // Atributos
    private String nombre;
    private String licencia;

    // Constructor vacío
    public Conductor(){}

    // Constructor
    public Conductor(String nombre, String licencia){
        this.nombre = nombre;
        this.licencia = licencia;
    };

    // Getters y Setters
    
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getLicencia(){
        return licencia;
    }

    public void setLicencia( String licencia ){
        this.licencia = licencia;
    }
    
    // mostrar información del conductor
    public void mostrarInfo() {
        System.out.println(toString()); // igual que en Vehiculo
    }

    // Método toString
    @Override
    public String toString() {
        return "--- INFORMACIÓN DEL CONDUCTOR ---" +
               "\nNombre: " + nombre +
               "\nLicencia: " + licencia;
    }
}
