package model;

public class RutaGastronomica extends ServicioTuristico {
    private String tipoComida;

    public RutaGastronomica(String nombre, double precio, String tipoComida) {
        super(nombre, precio);
        this.tipoComida = tipoComida;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Ruta Gastronómica: " + nombre + " | Precio: $" + precio + " | Comida: " + tipoComida);
    }
}
