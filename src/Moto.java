public class Moto extends Vehiculo {
    private int cilindrada;


    public Moto (String marca, double precio, int cilindrada){
        super (marca, precio);
        this.cilindrada = cilindrada; 


    }

    public int getCilindradra(){
        return cilindrada;
    }

    public void setCilindradra (int cilindrada){
        this.cilindrada = cilindrada;
    }

    public String mostrarDatos(){
        return "Moto:" + getMarca() + ",cilindrada:" + cilindrada +  "cc,precio:" + getPrecio(); 

    }


    
}
