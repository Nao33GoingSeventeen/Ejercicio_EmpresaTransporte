import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {
        EmpresaTransporte empresaTransporte = new EmpresaTransporte();
        Vehiculo vehiculo;
        Conductor conductor;
        Viaje viaje;
        //Variable para verificar si el usuario está ingresando bien los datos
        boolean datosCorrectos = true;
        // Scanner para ingresar los datos
        Scanner entrada = new Scanner(System.in);
        //Salir
        boolean salir = false;
        String opcion;
        String menuPrincipal = "\nBIENVENIDO A LA EMPRESA DE TRANSPORTES --UN VIAJE, ES UN SUEÑO REALIZADO-- " +
                      "\n Por favor escoja alguna de las siguentes opciones: " +
                      "\n 1. Sección Vehículos " + 
                      "\n 2. Sección Conductores " + 
                      "\n 3. Sección Viajes " + 
                      "\n 4. Mostrar información de la Empresa " + 
                      "\n 5. Salir del programa "; 

        //Bucle para el menú pricipal
        while (!salir) {
            System.out.println(menuPrincipal);
            opcion = entrada.next();
            // Switch case según la opción del menú principal
        switch (opcion) {
            case "1":
                // Declarar el menú para las funciones de los vehículos
                String menuVehiculos = "\n Por favor escoja algunas de las siguientes opciones: " +
                                        "\n1. Agregar Vehículo " +
                                        "\n2. Eliminar Vehiculo " +
                                        "\n3. Buscar Vehículo " +
                                        "\n4. Ver listas de los vehículos " +
                                        "\n5. Volver al menú principal ";

                System.out.println(menuVehiculos);
                String opcionMenuVehiculo = entrada.next();
                    // Switch case según la opción del menú de vehículos
                    switch (opcionMenuVehiculo) {
                        //Agregar vehículo
                        case "1":
                        // bucle por si el usuario ingresa mal los datos
                            do{
                                datosCorrectos = false;
                                System.out.println("Por favor, tenga de guía (copia y pega) el siguiente comando para agregar el vehiculo: " +
                                                "\n--> placa|modelo|tipo|capacidad (dato numérico) \n");
                                                    //   0      1     2     3 
                                
                                String[] comandoVehiculo = entrada.nextLine().split("\\|");
                                // Verificar los datos ingresados
                                try{
                                  empresaTransporte.agregarVehiculo(comandoVehiculo);                   
                                    datosCorrectos = true;
                                } 
                                // El usuario ingresa letras en los campos numéricos
                                catch (NumberFormatException e) {
                                    
                                    System.out.println("\n--- ERROR ---");
                                    System.out.println("\nCapacidad no tiene números válidos. Intente de nuevo. \n");
                                    datosCorrectos = false;
                                }
                                // El usuario no ingresa todos los espacios y borra los separadores '|'
                                catch (ArrayIndexOutOfBoundsException e) {
                                    System.out.println("\n--- ERROR ---");
                                    System.out.println("\nFaltan datos, ingrese todos los campos separados por '|'. Intente de nuevo.\n");
                                    datosCorrectos = false; 
                                }   
                                
                            } while(datosCorrectos != true);

                            break;
                        
                        // Eliminar Vehiculo
                        case "2":
                        System.out.println("\n----- ELIMINAR VEHÍCULO -----");
                                        System.out.println("Ingrese la placa del vehículo: \n");        
                                        String placaVehiculo = entrada.next();
                                        // Lllamar al método eliminarVehiculo de la clase empresa Transporte
                                        empresaTransporte.eliminarVehiculo(placaVehiculo);
                                        break;
                        
                        // Buscar vehiculo    
                        case "3":
                         System.out.println("\n----- BUSCAR VEHÍCULO -----");
                                        System.out.println("Ingrese la placa del vehículo: \n");        
                                        placaVehiculo = entrada.next();
                                        // Lllamar al método eliminarVehiculo de la clase empresa Transporte
                                        empresaTransporte.buscarVehiculo(placaVehiculo);
                                        break; 
                        
                        // Ver listas de los vehiculos
                        case "4":
                        System.out.println("\n ----- LISTAS VEHÍCULOS -----");
                         String menuListaVehiculos = "\n Por favor escoja algunas de las siguientes opciones: " +
                                        "\n1. Ver lista dependiendo de la capacidad mínima " +
                                        "\n2. Ver lista dependiendo del modelo " +
                                        "\n3. Volver al menú de vehiculos ";    
                        
                        System.out.println(menuListaVehiculos);
                        String opcionMenuListaVehiculo = entrada.next();
                        
                        // Switch case para las listas de vehiculos
                        switch (opcionMenuListaVehiculo) {
                            // Lista de capacidad mínima
                            case "1":
                             // bucle por si el usuario ingresa mal los datos
                            do{
                                datosCorrectos = false;
                                System.out.println("\nPor favor ingrese la capacidad mínima para la lista (valor numérico)");
                                int capacidadMinima = entrada.nextInt();
                                
                                // Verificar los datos ingresados
                                try{
                                  empresaTransporte.vehiculosCapacidadMinima(capacidadMinima);                  
                                    datosCorrectos = true;
                                } 
                                // El usuario ingresa letras en los campos numéricos
                                catch (NumberFormatException e) {
                                    
                                    System.out.println("\n--- ERROR ---");
                                    System.out.println("\nCapacidad no tiene números válidos. Intente de nuevo. \n");
                                    datosCorrectos = false;
                                }
                                
                            } while(datosCorrectos != true);     
                                
                                break;

                            //Lista de modelos
                            case "2":
                             System.out.println("\nPor favor ingrese el modelo para la lista ");
                                String modeloVehiculo = entrada.next();
                                empresaTransporte.vehiculosPorModelo(modeloVehiculo);
                                
                                break;
                        
                            default:
                                break;
                        }

                            
                    
                        default:
                            break;
                    }
                break;
        
            default:
                break;
        }
        }
        
    }
}
