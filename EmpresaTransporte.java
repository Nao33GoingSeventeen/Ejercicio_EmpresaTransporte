import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class EmpresaTransporte {
    //Atributos
    private static String nombre = "\n UN VIAJE, ES UN SUEÑO REALIZADO";
    private List<Vehiculo> listaVehiculos = new ArrayList<Vehiculo>();
    private List<Conductor> listaConductores = new ArrayList<Conductor>();
    private Stack<Viaje> historialViajes = new Stack<Viaje>();

    // Constructor vacío
    public EmpresaTransporte(){}
    
    //Constructor
    public EmpresaTransporte(List<Vehiculo> listaVehiculos, List<Conductor> listaConductores, Stack<Viaje> historialViajes) {

        this.listaVehiculos = listaVehiculos;
        this.listaConductores = listaConductores;
        this.historialViajes = historialViajes;
    }

    //Métodos Getters y Setters
    public static String getNombre() {
        return nombre;
    }

    public static void setNombre(String nombre) {
        EmpresaTransporte.nombre = nombre;
    }

    public List<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    // Agregar Vehículo
    // El parámetro que recibe es un arreglo de strings
    public void agregarVehiculo(String[] comandoVehiculo) {

        // Crear el vehiculo
        Vehiculo vehiculo = new Vehiculo(comandoVehiculo[0], 
                                        comandoVehiculo[1],
                                        comandoVehiculo[2], 
                                        Integer.parseInt(comandoVehiculo[3]));
        // agregar el vehiculo a la lista                        
        listaVehiculos.add(vehiculo);

        System.out.println("\n¡El vehículo ha sido registrado de forma exitosa!");
    }

    //Eliminar Vehículo
    public void eliminarVehiculo(String placaVehiculo) {
        boolean vehiculoNoEncontrado = true;
          // for para recorrer cada vehículo
        for (int i= 0; i<listaVehiculos.size(); i++) {

            Vehiculo vehiculo = listaVehiculos.get(i);
           // Condicional para verificar que el vehículo existe
            if (placaVehiculo.equalsIgnoreCase(vehiculo.getPlaca())) {
                listaVehiculos.remove(i);
                System.out.println("\n¡Vehículo eliminado con éxito! \n");
                vehiculoNoEncontrado = false;
                break; 
            }
        }

        if (vehiculoNoEncontrado) {
            System.out.println("\nNo se encontró un vehículo con esa placa.\n");
        }
        
    }

    //Buscar un vehiculo por su placa
    public void buscarVehiculo(String placaVehiculo){
        //Variable para verificar que se encontró el vehiculo
        boolean vehiculoNoEncontrado = true;
        //Recorrido for each para los vehiculos
        for (Vehiculo vehiculo : listaVehiculos) {
            if (vehiculo.getPlaca().equalsIgnoreCase(placaVehiculo)){
                vehiculo.mostrarInfo();
                vehiculoNoEncontrado = false;
                break;
            }
        }

        // No se encontró la placa del vehículo
            if (vehiculoNoEncontrado) {
            System.out.println("--- ERROR ---");
            System.out.println("No se encontró la placa del vehículo\n");
        }

    }

    // Mostrar la lista de vehículos con capacidad mínima
    public void vehiculosCapacidadMinima(int capacidadMinima){
        System.out.println("\n--- LISTA DE VEHICULOS CON CAPACIDAD DE " + capacidadMinima + " PERSONAS EN ADELANTE ---");
        // Recorrer la lista de vehiculos con capacidad de 4 o más
        for(Vehiculo vehiculo : listaVehiculos){
            if (vehiculo.getCapacidad() >= capacidadMinima) {
                vehiculo.mostrarInfo();
            } else {
                System.out.println("\nNo hay vehículos con esa capacidad mínima ");
            }
        }

    } 

     // Mostrar la lista de vehículos dependiendo el modelo
    public void vehiculosPorModelo(String modeloVehiculo){
        System.out.println("\n--- LISTA DE VEHICULOS DE MODELO " + modeloVehiculo + " ---");
        // Recorrer la lista de vehiculos con ese modelo
        for(Vehiculo vehiculo : listaVehiculos){
            if (vehiculo.getModelo().equalsIgnoreCase(modeloVehiculo)) {
                vehiculo.mostrarInfo();
            } else {
                System.out.println("\nNo hay vehículos con ese modelo ");
            }
        }

    } 

    // Mostrar el total de vehículos registrados y el promedio de su capacidad
    public void totalVehiculosYPromedio(){
        int suma = 0;
        // Recorrer la lista de Vehiculos
        for (Vehiculo vehiculo : listaVehiculos) {
            //sumar la capacidad de cada uno de los vehículos
            suma += vehiculo.getCapacidad(); 
        }

        // Se hace una conversión de dato en suma para obtener resultados tipo double
        double promedio = (double) suma / listaVehiculos.size();

        System.out.println("\nRESULTADOS: " +
                              "\nTotal de vehículos: " + listaVehiculos.size() +
                              "\nPromedio de la capacidad: " + promedio);
    }


    public List<Conductor> getListaConductores() {
        return listaConductores;
    }

    // Agregar Conductor
    // El parámetro que recibe es un arreglo de strings
    public void agregarConductor(String[] comandoConductor) {

        // Crear el conductor
        Conductor conductor = new Conductor(comandoConductor[0], 
                                            comandoConductor[1]);
        // agregar el conductor a la lista                        
        listaConductores.add(conductor);

        System.out.println("\n¡El Conductor ha sido registrado de forma exitosa!");
    }

    //Eliminar conductor
    public void eliminarConductor(String licenciaConductor) {
        boolean conductorNoEncontrado = true;
          // for para recorrer cada conductor
        for (int i= 0; i<listaConductores.size(); i++) {

            Conductor conductor = listaConductores.get(i);
           // Condicional para verificar que el conductor existe
            if (licenciaConductor.equalsIgnoreCase(conductor.getLicencia())) {
                listaConductores.remove(i);
                System.out.println("\n¡Conductor eliminado con éxito! \n");
                conductorNoEncontrado = false;
                break; 
            }
        }

        if (conductorNoEncontrado) {
            System.out.println("\nNo se encontró un conductor con esa licencia.\n");
        }
        
    }

     //Buscar un conductor por su licencia
    public void buscarConductor(String licenciaConductor){
        //Variable para verificar que se encontró el conductor
        boolean conductorNoEncontrado = true;
        //Recorrido for each para los conductores
        for (Conductor conductor : listaConductores) {
            if (conductor.getLicencia().equalsIgnoreCase(licenciaConductor)){
                conductor.mostrarInfo();
                conductorNoEncontrado = false;
                break;
            }
        }

        // No se encontró la licencia del conductor
            if (conductorNoEncontrado) {
            System.out.println("--- ERROR ---");
            System.out.println("No se encontró la licencia del conductor\n");
        }

    }

    public Stack<Viaje> getHistorialViajes() {
        return historialViajes;
    }

   // Registrar viajes
    // El parámetro que recibe es un arreglo de strings
    public void registrarViaje(String[] comandoViaje) {

        // Crear el viaje
        Viaje viaje = new Viaje((comandoViaje[1]), 
                                Double.parseDouble(comandoViaje[5]));
        // agregar el viaje a la lista                        
        historialViajes.push(viaje);

        System.out.println("\n¡El viaje ha sido registrado de forma exitosa!");
    }

    // Mostrar el último viaje
    public Viaje mostrarUltimoViaje(){
        // Verificar si hay viajes
        if (!historialViajes.isEmpty()){
            Viaje viaje = historialViajes.peek();
            System.out.println(viaje.toString());
            return viaje;
        } else{
            System.out.println("\nAún no hay viajes registrados ");
            return null;
        }  
    
    }

    //deshacer último Viaje
    public void deshacerUltimoViaje() {
        // desechar el último viaje ingresado
        historialViajes.pop();
        
        System.out.println("\n¡El último viaje ingresado ha sido desechado!");
    }

    //Mostrar la información de la empresa
    public void mostrarDatosempresa(){
        System.out.println("---- INFORMACIÓN GENERAL DE LA EMPRESA " + nombre + " ----\n" );

        // Mostrar todos los vehiculos
        System.out.println("\n*************************");
        for (Vehiculo vehiculo : listaVehiculos) {
            System.out.println("\n----------------------");
            vehiculo.mostrarInfo(); 
        }

        // Mostrar todos los viajes
        System.out.println("\n*************************");
        for (Conductor conductor : listaConductores) {
            System.out.println("\n----------------------");
            conductor.mostrarInfo();
        }

        //Mostrar todos los viajes 
        System.out.println("\n*************************");
        for (int i = historialViajes.size() - 1; i >= 0; i--) {
            System.out.println("\n----------------------");
            System.out.println(historialViajes.get(i).toString());
        }


        System.out.println("\nCantidad de conductores: " + listaConductores.size() + "\n");
        System.out.println("\nCantidad de vehiculos: " + listaVehiculos.size() + "\n");
        System.out.println("\nCantidad de viajes: " + historialViajes.size());
    }

       // Asignar conductores y vehiculos a los viajes

    public boolean asignarVehiculoAConductor(String licenciaConductor, String placaVehiculo, int codigoViaje) {

        boolean viajeEncontrado = false;

            // Recorrido foreach para los viajes
            for (Viaje viaje : historialViajes) {
                if (viaje.getCodigo() == codigoViaje) {
                    viajeEncontrado = true;

                    //recorrido foreach para los conductores
                    for (Conductor conductor : listaConductores) {
                        if (conductor.getLicencia().equalsIgnoreCase(licenciaConductor)) {

                        // Recorrido foreach para los vehículos
                        for (Vehiculo vehiculo : listaVehiculos) {
                            if (vehiculo.getPlaca().equalsIgnoreCase(placaVehiculo)) {

                                // Asignar vehiculo y conductor al viaje
                                viaje.setVehiculo(vehiculo);
                                viaje.setConductor(conductor);
                                System.out.println("El viaje con código: " + viaje.getCodigo() +
                                                " fue asignado al conductor con nombre: " + conductor.getNombre()+
                                                " con el vehículo de placa: " + vehiculo.getPlaca() + "\n" );
                                conductor.mostrarInfo();
                                vehiculo.mostrarInfo();
                                return true; // éxito
                            }
                        }

                        // Si no se encontró la placa del vehículo
                        System.out.println("--- ERROR ---");
                        System.out.println("No se encontró la placa del vehículo\n");
                        return false;
                    }    
                }

            // Si no se encontró la licencia del conductor
                System.out.println("--- ERROR ---");
                System.out.println("No se encontró la licencia del conductor\n");
                return false;

            }
        }
        // Si después de recorrer todos los viajes no se encontró el código
        if (!viajeEncontrado) {
            System.out.println("--- ERROR ---");
            System.out.println("No se encontró el código del viaje\n");
        }

        return false;
    
    }

}