package pe.edu.cibertec.demoserenitytest.definitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import pe.edu.cibertec.demoserenitytest.steps.ProductoSteps;

public class ProductoDefinitions {


    @Steps
    ProductoSteps productoSteps;

    @Dado("que el usuario configura el servicio de catálogo de productos")
    public void queElUsuarioConfiguraElServicioDeCatalogoDeProductos(){
        productoSteps.establecerEndpointBase();
    }

    @Cuando("consulta el producto con el identificador {int}")
    public void consultaElProductoConElIdentificador(int id){
        productoSteps.consultarProductoPorId(id);
    }

    @Entonces("la API responde un código de estado {int}")
    public void laAPIRespondeUnCodigoDeEstado(int codigo){
        productoSteps.verificarCodigoEstado(codigo);
    }

    @Y("el cuerpo de la respuesta contiene el titulo {string}")
    public void elCuerpoDeLaRespuestaContieneElTitulo(String titulo){
        productoSteps.verificarTituloProducto(titulo);
    }

}
