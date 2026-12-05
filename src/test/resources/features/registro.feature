@registro
Feature: Registro de clientes en ParaBank

  @smoke
  Scenario: Registro exitoso de un nuevo cliente
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    And completa el formulario de registro con datos validos
      | nombre        | Ana          |
      | apellido      | Torres       |
      | direccion     | Av. Lima 123 |
      | ciudad        | Lima         |
      | estado        | Lima         |
      | codigoPostal  | 15001        |
      | telefono      | 999888777    |
      | ssn           | 123-45-6789  |
      | clave         | clave123     |
      | confirmacion  | clave123     |
    Then deberia ver el titulo de bienvenida con su usuario
    And deberia ver el mensaje de registro exitoso

  @validaciones
  Scenario Outline: Validaciones del formulario de registro
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    And intenta registrarse con los siguientes datos
      | nombre       | <nombre>       |
      | apellido     | <apellido>     |
      | direccion    | <direccion>    |
      | ciudad       | <ciudad>       |
      | estado       | <estado>       |
      | codigoPostal | <codigoPostal> |
      | telefono     | <telefono>     |
      | ssn          | <ssn>          |
      | usuario      | <usuario>      |
      | clave        | <clave>        |
      | confirmacion | <confirmacion> |
    Then deberia ver el mensaje de error de <campo> "<mensaje>"

    Examples:
      | nombre | apellido | direccion    | ciudad | estado | codigoPostal | telefono  | ssn         | usuario | clave    | confirmacion | campo        | mensaje                                  |
      |        | Torres   | Av. Lima 123 | Lima   | Lima   | 15001        | 999888777 | 123-45-6789 |         | clave123 | clave123     | nombre       | First name is required.                  |
      | Ana    | Torres   | Av. Lima 123 | Lima   | Lima   | 15001        | 999888777 |             |         | clave123 | clave123     | SSN          | Social Security Number is required.      |
      | Ana    | Torres   | Av. Lima 123 | Lima   | Lima   | 15001        | 999888777 | 123-45-6789 |         | clave123 | otraClave    | confirmacion | Passwords did not match.                 |
