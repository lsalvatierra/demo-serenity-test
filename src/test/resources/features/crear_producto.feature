# language: es
Característica: Gestión y registro de nuevo producto en catálogo

  @CreacionProducto
  Escenario: Registrar exitosamente un producto mediante solicitud POST
    Dado que el usuario inicia la consola de registro de productos
    Cuando envía los datos para registrar el producto "Teclado Mecánico RGB" con precio 89.99
    Entonces la API responde confirmando la creación con código de estado 201
    Y la respuesta contiene el ID generado para el nuevo producto