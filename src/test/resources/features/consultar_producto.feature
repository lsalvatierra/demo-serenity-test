# language: es
Característica: Consulta de catálogo de productos

  @RegresionSimple
  Escenario: Consultar los datalles de un producto existente por su ID
    Dado que el usuario configura el servicio de catálogo de productos
    Cuando consulta el producto con el identificador 1
    Entonces la API responde un código de estado 200
    Y el cuerpo de la respuesta contiene el titulo "Fjallraven - Foldsack No. 1 Backpack"
