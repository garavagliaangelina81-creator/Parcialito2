public class Main {
    public static void main(String[] args) {
        Vehiculo v1 = new Auto("Toyota", 30000, 4);
        Vehiculo v2 = new Moto("Honda", 15000, 250);
        Vehiculo v3 = new Auto("Ford", 28000, 5);

        Vehiculo[] lista = {v1, v2, v3};

        Concesionaria concesionaria = new Concesionaria();

        // Polimorfismo
        concesionaria.mostrarInformacion(v1);
        concesionaria.mostrarInformacion(v2);

        // Ordenamiento
        concesionaria.ordenarPorPrecio(lista);
        System.out.println("\nVehículos ordenados por precio:");
        for (Vehiculo v : lista) {
            System.out.println(v.mostrarDatos());
        }

        // Búsqueda
        System.out.println("\nBuscando 'Honda':");
        Vehiculo encontrado = concesionaria.buscarPorMarca(lista, "Honda");
        if (encontrado != null)
            System.out.println("Encontrado: " + encontrado.mostrarDatos());
    }
}
