public class Vehiculo {
    private String marca; 
    private double precio; 

    public Vehiculo(String marca, double precio){
        this.marca = marca;
        this.precio = precio;
    }

    public String getMarca(){
        return marca;
    }

    public double getPrecio(){
        return precio;

    }

    public  void setMarca (String marca){
        this.marca = marca;
    }

    public void setPrecio (double precio){
        this.precio = precio;
    }
    public String mostrarDatos(){
        return "Vehiculo:" + marca + " -Precio:" + precio; 
    }
   
}