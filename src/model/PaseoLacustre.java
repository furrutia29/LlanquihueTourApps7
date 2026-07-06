package model;

public  class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, double precio, String tipoEmbarcacion) {
        super(nombre, precio);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Paseo Lacustre: " + nombre + " | Precio: $" + precio + " | Embarcación: " + tipoEmbarcacion);
    }
}
