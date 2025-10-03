Feature: Gestión de usuarios en ReqRes API
  asegurar que la creación y consulta funcionen correctamente

  Scenario: Crear usuario y validar datos
    Given Se realiza el envio de una solicitud POST al endpoint "/users" con los datos:
      | name       | job                 |
      | Test User  | Automation Engineer |
    Then Se valida la respuesta y debe tener el código de estado 201
    And extraigo el ID del usuario creado
    When se realiza el envío una solicitud GET al endpoint "/users/{id}"
    Then se valida respuesta debe tener el código de estado 200