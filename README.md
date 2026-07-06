# Llanquihue Tour App

## Descripción
En esta séptima semana se extendió la jerarquía de clases incorporando el uso de colecciones y la sobrescritura de métodos. El sistema permite almacenar diferentes tipos de servicios en una misma colección y mostrar su información de forma polimórfica.

## Estructura
* `model/`: Contiene la superclase `ServicioTuristico` y las subclases `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`.
* `data/`: Contiene la clase `GestorServicios` con la colección polimórfica.
* `ui/`: Contiene la clase `Main` para la ejecución del programa.

## Instrucciones de compilación y ejecución
1. Clonar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA (o cualquier IDE de Java).
3. Navegar al paquete `ui` y ejecutar la clase `Main.java`.