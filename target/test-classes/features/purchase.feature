Feature: Compra en Demoblaze

  Scenario: Flujo de compra E2E
    Given que el usuario abre Demoblaze
    When agrega dos productos al carrito
    And completa el formulario de compra
    Then se confirma la compra exitosamente

  Scenario: Compra con datos desde CSV
    Given que el usuario abre Demoblaze
    When agrega dos productos al carrito
    And completa el formulario de compra desde csv "buyers.csv"
    Then se confirma la compra exitosamente