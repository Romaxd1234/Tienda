import java.util.ArrayList;

class Factura {//ESTA CLASE SE ENCARGA DE CREAR EL OJETO FACTURA Y CREAR LOS METODOS PARA REALIZARLA

    private ArrayList<Producto> productos;
    private double subtotal;
    private double iva;
    private double total;

    private final double IVA_PORCENTAJE = 0.16;

    public Factura(ArrayList<Producto> productos) {
        this.productos = new ArrayList<>(productos);
        calcularTotales();
    }

    private void calcularTotales() {
        subtotal = 0;

        for (Producto p : productos) {
            subtotal += p.getPrecio();
        }

        iva = subtotal * IVA_PORCENTAJE;
        total = subtotal + iva;
    }

    public void mostrarFactura() {

        System.out.println("----- FACTURA -----");

        for (Producto p : productos) {
            System.out.println(p.getNombre() + " - $" + p.getPrecio());
        }

        System.out.println("-------------------");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("IVA (16%): $" + iva);
        System.out.println("TOTAL: $" + total);
    }

    public double getTotal() {
        return total;
    }
}