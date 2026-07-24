package pe.edu.cibertec.demoserenitytest;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        plugin = {"pretty"},
        features = "src/test/resources/features",
        glue = "pe.edu.cibertec.demoserenitytest.definitions",
        tags = "@RegresionSimple or @CreacionProducto"
)
public class RunnerTest {
    // La clase se deja completamente vacía.
    // Las anotaciones de JUnit 5 Suite se encargan de orquestar Cucumber.
}
