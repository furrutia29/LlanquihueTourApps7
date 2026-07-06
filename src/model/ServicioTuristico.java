package model;

public abstract class ServicioTuristico {
    protected String nombre;
    protected double precio;

    public ServicioTuristico(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    public abstract void mostrarInformacion();
}