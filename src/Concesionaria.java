public class Concesionaria {
    public void mostrarInformacion(Vehiculo vehiculo){ 
    System.out.println(vehiculo.mostrarDatos());
    }

    public void ordenarPorPrecio(Vehiculo[] vehiculos){
         for (int i = 0; i < vehiculos.length - 1; i++) {
    for (int j = 0; j < vehiculos.length - 1 - i; j++) {
        if (vehiculos[j].getPrecio() < vehiculos[j + 1].getPrecio()) {
            Vehiculo aux = vehiculos[j];
            vehiculos[j] = vehiculos[j + 1];
            vehiculos[j + 1] = aux;
        }
    }
}
    }
public Vehiculo buscaPorMarca(Vehiculo[] vehiculos, String marcaBuscada){
    for( Vehiculo vehiculo : vehiculos ){
        if ( vehiculo.getMarca().equalsIgnoreCase(marcaBuscada)){ 
        return vehiculo;
    }
}
System.out.println("nose encontro marca con la vehiulo" + marcaBuscada);


return null; 


    }

}
