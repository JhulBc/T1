public class Cliente {

    // Atributos
    private String dni;
    private String nombre;
    private String correo;

    //Constructor
    public Cliente(String dni, String nombre, String correo) {
        setDni(dni);
        setNombre(nombre);
        setCorreo(correo);
    }

    // Getters
    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    // Setters
    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "Cliente [dni=" + dni + ", nombre=" + nombre + ", correo=" + correo + "]";
    }
}
