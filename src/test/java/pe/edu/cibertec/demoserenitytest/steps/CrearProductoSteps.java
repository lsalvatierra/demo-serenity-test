package pe.edu.cibertec.demoserenitytest.steps;

import io.restassured.http.ContentType;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

public class CrearProductoSteps {

    private static final String BASE_URL = "https://fakestoreapi.com/products";

    @Step("Configurar la URL base de la pasarela de productos")
    public void establecerEndpointBase() {
        // Metodo de soporte para trazabilidad BDD
    }

    @Step("Enviar solicitud POST para registrar el producto '{0}' con precio {1}")
    public void registrarNuevoProducto(String titulo, double precio) {
        // 1. Construir el objeto Java (Payload)
        ProductoRequest nuevoProducto = new ProductoRequest(
                titulo,
                precio,
                "Producto registrado mediante prueba automatizada",
                "https://i.pravatar.cc/150",
                "electronics"
        );

        // 2. Transacción HTTP POST usando SerenityRest
        SerenityRest.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON) // Cabecera Content-Type: application/json
                .body(nuevoProducto)             // Rest Assured convierte el Record a JSON
                .when()
                .post();                         // Petición HTTP POST
    }

    @Step("Validar que el código HTTP sea {0}")
    public void verificarCodigoEstado(int statusCode) {
        SerenityRest.then().statusCode(statusCode);
    }

    @Step("Validar que la API haya devuelto un ID válido de producto")
    public void verificarIdGenerado() {
        SerenityRest.then()
                .body("id", notNullValue())
                .body("id", greaterThan(0));
    }
}
