public class User {//AQUI SEHACE LA CREACION DEL OBJETO USUARIO
    private String nombre;
    private String pasword;

    public User (String nombre, String pasword){
        this.nombre = nombre;
        this.pasword= pasword;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        nombre = nombre;
    }

    public String getPasword() {
        return pasword;
    }

    public void setPasword(String pasword) {
        this.pasword = pasword;
    }
}
