import java.util.ArrayList;

public class Libreria {

    // Atributos
    // Relaciones: una Libreria tiene muchos Libros, Clientes, Ventas y Reservas
    private ArrayList<Libro> libros;
    private ArrayList<Cliente> clientes;
    private ArrayList<Venta> ventas;
    private ArrayList<Reserva> reservas;

    //Constructor
    public Libreria() {
        this.libros   = new ArrayList<Libro>();
        this.clientes = new ArrayList<Cliente>();
        this.ventas   = new ArrayList<Venta>();
        this.reservas = new ArrayList<Reserva>();
    }

    // Getters
    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Venta> getVentas() {
        return ventas;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

    // Setters
    public void setLibros(ArrayList<Libro> libros) {
        this.libros = libros;
    }

    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    public void setVentas(ArrayList<Venta> ventas) {
        this.ventas = ventas;
    }

    public void setReservas(ArrayList<Reserva> reservas) {
        this.reservas = reservas;
    }

    @Override
    public String toString() {
        return "Libreria [libros=" + libros.size() + ", clientes=" + clientes.size()
                + ", ventas=" + ventas.size() + ", reservas=" + reservas.size() + "]";
    }
}
