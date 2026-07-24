package pe.edu.cibertec.demoserenitytest.steps;

public record ProductoRequest(String title,
                              double price,
                              String description,
                              String image,
                              String category) {
}
