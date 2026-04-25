import java.time.LocalDate;

public class Reserva {

    // Atributos
    private int id;
    private LocalDate fecha;

    // Relaciones: una Reserva tiene un Libro y un Cliente
    private Libro libro;
    private Cliente cliente;

    //Constructor
    public Reserva(int id, LocalDate fecha, Libro libro, Cliente cliente) {
        setId(id);
        setFecha(fecha);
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

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Reserva [id=" + id + ", fecha=" + fecha
                + ", libro=" + libro.getTitulo() + ", cliente=" + cliente.getNombre() + "]";
    }
}
