@basic-flow @not-requiere-login
Feature: Flujos básicos estables

  @login-and-add
  Scenario: Login y agregar producto básico
    Given que el usuario está en la página de login de Saucedemo
    When el usuario ingresa el username "standard_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    When el usuario agrega el producto número 1 al carrito
    Then el contador del carrito muestra 1 items

  @add-multiple
  Scenario: Agregar múltiples productos
    Given que el usuario está en la página de login de Saucedemo  
    When el usuario ingresa el username "standard_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    And el usuario agrega el producto número 3 al carrito
    Then el contador del carrito muestra 3 items