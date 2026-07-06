package model;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, double precio, String lugarHistorico) {
        super(nombre, precio);
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Excursión Cultural: " + nombre + " | Precio: $" + precio + " | Lugar: " + lugarHistorico);
    }
}
