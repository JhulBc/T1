import java.time.LocalDate;

public class Venta {

    // Atributos
    private int id;
    private LocalDate fecha;
    private int cantidad;

    // Relaciones: una Venta tiene un Libro y un Cliente
    private Libro libro;
    private Cliente cliente;

    //Constructor
    public Venta(int id, LocalDate fecha, int cantidad, Libro libro, Cliente cliente) {
        setId(id);
        setFecha(fecha);
        setCantidad(cantidad);
        setLibro(libro);
        setCliente(cliente);
    }

    // Getters
    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Libro getLibro() {
        return libro;
    }

    public Cliente getCliente() {
        return cliente;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Venta [id=" + id + ", fecha=" + fecha + ", cantidad=" + cantidad
                + ", libro=" + libro.getTitulo() + ", cliente=" + cliente.getNombre() + "]";
    }
}
