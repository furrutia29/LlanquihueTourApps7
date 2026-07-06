package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    // Declaración de la colección polimórfica
    private List<ServicioTuristico> listaServicios;

    public GestorServicios() {
        listaServicios = new ArrayList<>();
        cargarServicios();
    }

    // Carga manual de 5 instancias combinadas
    private void cargarServicios() {
        listaServicios.add(new RutaGastronomica("Sabores del Sur", 25000, "Comida Típica"));
        listaServicios.add(new PaseoLacustre("Vuelta al Lago", 15000, "Catamarán"));
        listaServicios.add(new ExcursionCultural("Mitos Locales", 30000, "Iglesias Históricas"));
        listaServicios.add(new RutaGastronomica("Cata Cervecera", 18000, "Cervecería Artesanal"));
        listaServicios.add(new PaseoLacustre("Atardecer en el Río", 20000, "Lancha Rápida"));
    }
    public void mostrarTodosLosServicios() {
        System.out.println("=== Catálogo de Servicios Turísticos ===");
        for (ServicioTuristico servicio : listaServicios) {
            servicio.mostrarInformacion();
        }
    }
}