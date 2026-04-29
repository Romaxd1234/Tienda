public class Producto { //ESTA CLASE SE ENCARGA DE CREAR EL OBJETO PRODUCTO
    private String nombre;
    private double precio;

    public Producto (String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
    }
    public String getNombre (){
        return nombre;
    }
    public double getPrecio (){
        return precio;
    }
    public String toString(){

        return "Producto: " + nombre + " | Precio : $" + precio;
    }

}