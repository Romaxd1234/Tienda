import java.util.ArrayList;
import java.util.Scanner;

class SistemaProductos {

    static ArrayList<Producto> lista = new ArrayList<>();
    static ArrayList<Producto> inve = new ArrayList<>();
    static ArrayList<User> usuario = new ArrayList<>();
    static ArrayList<Factura> facturas = new ArrayList<>();
    static Scanner scaner = new Scanner(System.in);

    public static void main(String[] args) {


        int option;

        do {
            System.out.println("¿Eres vendedor o comprador?");//CREACION DEL MENU PARA EL LOGIN
            System.out.println("1. Vendedor");
            System.out.println("2. Comprador");
            System.out.println("0. Salir");

            option = scaner.nextInt();
            scaner.nextLine();

            switch (option) {//AQUI SE CREA LA LOGICA DE SELECCION DETRAS DE LOS PRINTS DEL MENU
                case 1:
                    RegistrarProducto();
                    break;
                case 2:
                    iniciarSesion();
                    break;
                case 0:
                    System.out.println("Saliendo...");

                    break;
            }

        } while (option != 0);
    }

    static void RegistrarProducto() { //AQUI COMO SU NOMBRE LO DICE, ES EL REGISTRO DEL PRODUCTO
        System.out.println("Registro de productos:");

        System.out.println("Ingresa el nombre:");
        String nombre = scaner.nextLine();//UTILIZANDO ELESCANER SE ASIGNA EL NOMBRE Y PRECIO

        System.out.println("Ingresa el precio:");
        double precio = scaner.nextDouble();
        scaner.nextLine();

        Producto p = new Producto(nombre, precio);
        inve.add(p);

        System.out.println("Producto guardado.");
    }

    static void iniciarSesion() {//ESTE ES EL METODO DE EL REGISTRO DE USUARIO
        int op;

        do {
            System.out.println("1. Registrarte");
            System.out.println("2. Iniciar sesión");
            op = scaner.nextInt();
            scaner.nextLine();

            switch (op) {
                case 1:
                    System.out.println("Usuario:");
                    String nombre = scaner.nextLine();
                    if(usuario.contains(nombre)){//AQUI SE USA EL IF PARA VERIFICAR SI LOS USUARION INGRESADOS YA ESTAN REGISTRADOS
                        System.out.println("usuario registrado en el sistema");
                    }else{
                        System.out.println("Contraseña:");
                        String contra = scaner.nextLine();

                        usuario.add(new User(nombre, contra));//DE LO CONTRARIO(SI NO ESTAN REGISTRADOS) SE REGISTRAN
                        break;
                    }


                case 2:
                    System.out.println("Usuario:");
                    String nombre2 = scaner.nextLine();

                    System.out.println("Password:");
                    String pass = scaner.nextLine();

                    if (login(nombre2, pass)) {//SI EL NOMBRE INGRESADO ESTA CORRECTO SE INICIA SESION
                        System.out.println("Bienvenido ");
                        menu();
                    } else {
                        System.out.println("Datos incorrectos");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");

            }
        } while (op != 0);


        System.out.println("Listo");
    }

    static void menu() {//AQUI ESTA EL MENU PRINCIPAL DEL USUARIO (CLIENTE)
        int opcion;

        do {
            System.out.println("Bienvenido ");
            System.out.println("1. Ver productos");
            System.out.println("2. Comprar productos");
            System.out.println("3. Eliminar");
            System.out.println("4. Buscar");
            System.out.println("5. Factura");
            System.out.println("0. Salir");

            opcion = scaner.nextInt();
            scaner.nextLine();

            switch (opcion) {//EN ESTE SWITCH SOLO SE MANDAN A LLAMAR LOS METODOS
                case 1:
                    RevisarProducto();
                    break;
                case 2:
                    ComprarProducto();
                    break;
                case 3:
                    EliminarProductos();
                    break;
                case 4:
                    FiltrarProducto();
                    break;
                case 5://AQUI SE ESTA UTILIZANDO EL OBJETO FACTURA PARA REALIZARLA
                    Factura f = new Factura(lista);
                    facturas.add(f);
                    f.mostrarFactura();
                    lista.clear();
                    break;
            }

        } while (opcion != 0);
    }

    static void RevisarProducto() {//ESTE METODO SE ENCARGA DE IMPRIMIR LOS PRODUCTOS QUE ESTAN EN LA LISTA
        if (lista.isEmpty()) {
            System.out.println("No hay productos");
            return;
        }

        for (int i = 0; i < lista.size(); i++) {
            System.out.println(i + ". " + lista.get(i));
        }
    }

    static void ComprarProducto() {//ESTE METODO SE ENCARGA DE HACER LA COMPRA DE PRODUCTOS, Y TIENE UNA VALIDACION QUE HACE UN PRINT SI LA LISTA ESTA VACIA
        if (inve.isEmpty()) {
            System.out.println("No hay nada en el stok.");
        } else {


            for (int i = 0; i < inve.size(); i++) {
                System.out.println(i + ". " + inve.get(i));
            }

            System.out.println("Selecciona el índice del producto:");
            int inventario = scaner.nextInt();
            scaner.nextLine();


            if (inventario >= 0 && inventario < inve.size()) {
                Producto p = inve.get(inventario);

                lista.add(p);
                System.out.println("Producto agregado: " + p);

                inve.remove(inventario);

            } else {
                System.out.println("indice invalido.");
            }
        }
    }

    static void EliminarProductos() {//ESTE METODO SE ENCARGA DE ELIMINAR LOS PRODUCTOS DE LA LISTA DE COMPRA POR SI ES QUE ELUSUARIO SE EQUIVOCO AL METERLA EN EL CARRITO; REGRESANDO EL PRODUCTO AL STOK
        RevisarProducto();

        if (lista.isEmpty()) {
            System.out.println("No has comprado nada.");
        } else {


            for (int i = 0; i < lista.size(); i++) {
                System.out.println(i);
            }

            System.out.println("Selecciona el índice del producto:");
            int borrar = scaner.nextInt();
            scaner.nextLine();


            if (borrar >= 0 && borrar < lista.size()) {
                Producto p = lista.get(borrar);

                inve.add(p);
                System.out.println("Producto devuelto: " + p);

                lista.remove(borrar);

            } else {
                System.out.println("indice invalido.");
            }
        }
    }

    static void FiltrarProducto() {//ESTE METODO SE ENCARGA DE BUSCAR PRODUCTOS EN EL STOK PARA VER SI ESTAN DISPOIBLES, Y EL PRECIO(NO IMPORTA SI ESTA ESCRITO EN MAYUSCULA O MINUSCULA

        System.out.println("Buscar:");
        String filtro = scaner.nextLine().toLowerCase();

        for (Producto p : lista) {
            if (p.getNombre().toLowerCase().contains(filtro)) {
                System.out.println(p);
            }
        }
    }

    static boolean login(String nombre, String pass) {//EN ESTE METODO SE HACE LA BUSQUEDA EN EL ARRAY DE LOS USUARIOS HACIENDO MENCION AL OBJETO USUARIO PARA VALIDAR SI LA CONTRASEÑA Y NOMBRE SON CORRESPODIENTES A DICHO OBJETO
        if (usuario.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        }
        for (User u : usuario) {
            if (u.getNombre().equals(nombre) && u.getPasword().equals(pass)) {
                return true;
            }
        }
        return false;
    }
}