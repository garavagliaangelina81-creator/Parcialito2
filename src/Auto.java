public class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto (String marca, double precio, int cantidadPuertas ){
        super (marca,precio); 
        this.cantidadPuertas = cantidadPuertas;

    }

    public int getCantidadPuertas(){
        return cantidadPuertas;
    }

    public void setCantidadPuertas (int cantidadPuertas){
        this.cantidadPuertas = cantidadPuertas; 

    }

    public String mostrarDatos(){
        return "Auto:" + getMarca() + ",puertas:" + getCantidadPuertas() + ",precio:" + getPrecio();
    }


    
}
