public class Vehiculo {
    // Atributos
    private String placa;
    private String modelo;
    private String tipo;
    private int capacidad;

    //Constructor vacío
    public Vehiculo(){}    

    // constructor
    public Vehiculo (String placa, String modelo, String tipo, int capacidad){
        this.placa = placa;
        this.modelo = modelo;
        this.tipo = tipo;
        this.capacidad = capacidad;
    }

    // Métodos Getters y Setters
    public String getPlaca(){
        return placa;
    }

    public void setPlaca( String placa ){
        this.placa = placa;
    }

    public String getModelo(){
        return modelo;
    }

    public void setModelo( String modelo ){
        this.modelo = modelo;
    }

    public String getTipo(){
        return tipo;
    }

    public void setTipo( String tipo ){
        this.tipo = tipo;
    }

    public int getCapacidad(){
        return capacidad;
    }

    public void setCapacidad( int capacidad ){
        this.capacidad = capacidad;
    }

    // Mostrar información del vehículo
      public void mostrarInfo() {
        System.out.println(toString()); // usa el toString para mantener consistencia
    }

    // Método toString para devolver la información en texto
    @Override
    public String toString() {
        return "--- INFORMACIÓN DEL VEHÍCULO ---" +
               "\nPlaca: " + placa +
               "\nModelo: " + modelo +
               "\nTipo: " + tipo +
               "\nCapacidad: " + capacidad + " personas";
    }
}
