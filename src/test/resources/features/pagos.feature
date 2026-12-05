@pagos
Feature: Pago de servicios (Bill Pay)

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Pago exitoso de servicio desde la cuenta principal
    When realiza un pago de servicio con los siguientes datos
      | nombre        | <beneficiario>  |
      | direccion     | Av. Principal 1 |
      | ciudad        | Lima            |
      | estado        | Lima            |
      | codigoPostal  | 15001           |
      | telefono      | 999888777       |
      | cuenta        | 123456789       |
      | monto         | <monto>         |
    Then deberia ver el titulo de pago "Bill Payment Complete"
    And deberia ver el mensaje de pago exitoso para "<beneficiario>" por "<monto>"

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: Cuentas que no coinciden al pagar un servicio
    When intenta realizar un pago con cuentas que no coinciden
      | nombre        | Luz del Sur     |
      | direccion     | Av. Principal 1 |
      | ciudad        | Lima            |
      | estado        | Lima            |
      | codigoPostal  | 15001           |
      | telefono      | 999888777       |
      | cuenta        | 123456789       |
      | cuentaDiferente | 987654321     |
      | monto         | 50              |
    Then deberia ver el mensaje de error de cuenta "The account numbers do not match."
