package pe.edu.cibertec.demoserenitytest.definitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import pe.edu.cibertec.demoserenitytest.steps.CrearProductoSteps;

public class CrearProductoDefinitions {

    @Steps
    CrearProductoSteps crearProductoSteps;

    @Dado("que el usuario inicia la consola de registro de productos")
    public void queElUsuarioIniciaLaConsolaDeRegistroDeProductos() {
        crearProductoSteps.establecerEndpointBase();
    }

    @Cuando("envía los datos para registrar el producto {string} con precio {double}")
    public void enviaLosDatosParaRegistrarElProductoConPrecio(String titulo, double precio) {
        crearProductoSteps.registrarNuevoProducto(titulo, precio);
    }

    @Entonces("la API responde confirmando la creación con código de estado {int}")
    public void laApiRespondeConfirmandoLaCreacionConCodigoDeEstado(int codigoStatus) {
        crearProductoSteps.verificarCodigoEstado(codigoStatus);
    }

    @Y("la respuesta contiene el ID generado para el nuevo producto")
    public void laRespuestaContieneElIdGeneradoParaElNuevoProducto() {
        crearProductoSteps.verificarIdGenerado();
    }
}
