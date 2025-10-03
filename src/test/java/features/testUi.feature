Feature: Tabla de gastos
  Como usuario deseo ingresar a tabla de gastos y validar los valores almacenados

  Scenario: Ingresar a la url con usuario y contraseña y redirigirse a la tabla de gastos
    Given El usuario se encuentre en la pagina de inicio
    When Digita el usuario "testuser" y la contraseña "testpassword"
    And Da clic en el boton log in
    Then Debe permitir el ingreso
    And y se debe redirigirse a la tabla de gastos
    And Validar que muestre 6 transacciones en la tabla
    And Validar que el balance total sea de 350
    And Validar que la tendencia a la baja es del %7
    And Validar que el credito disponible sea de 17,800
    And Validar que la dueda a la fecha sea de 180
    And Validar que los valores positivos sean de color verde y ser 4
    And Validar que los valores negativos sean de color rojo y ser 2
