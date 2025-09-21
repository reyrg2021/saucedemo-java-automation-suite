@cart-view @not-requiere-login
Feature: Visualización del carrito
    Como usuario del sistema
    Quiero poder ver los productos en mi carrito
    Para revisar mi selección antes de proceder al checkout

    Background:
        Given que el usuario está en la página de login de Saucedemo

    @smoke @standard-user @cart-basic
    Scenario: Ver carrito con un producto agregado
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inventario
        
        When el usuario agrega el producto "Sauce Labs Backpack" al carrito
        Then el contador del carrito muestra 1 items
        
        When el usuario hace click en el carrito
        Then el usuario está en la página del carrito
        And el carrito contiene 1 producto
        And el producto "Sauce Labs Backpack" está en el carrito con precio "$29.99"

    @standard-user @cart-multiple
    Scenario: Ver carrito con múltiples productos
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        
        When el usuario agrega el producto "Sauce Labs Backpack" al carrito
        And el usuario agrega el producto "Sauce Labs Bike Light" al carrito
        Then el contador del carrito muestra 2 items
        
        When el usuario hace click en el carrito
        Then el carrito contiene 2 productos
        And el producto "Sauce Labs Backpack" está en el carrito con precio "$29.99"
        And el producto "Sauce Labs Bike Light" está en el carrito con precio "$9.99"

    @standard-user @cart-navigation
    Scenario: Navegar de carrito de vuelta al inventario
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        And el usuario agrega un producto al carrito
        
        When el usuario hace click en el carrito
        Then el usuario está en la página del carrito
        
        When el usuario hace click en Continue Shopping
        Then el usuario está en la página de inventario

    @standard-user @cart-empty
    Scenario: Ver carrito vacío después de remover productos
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        And el usuario agrega 2 productos al carrito
        
        When el usuario hace click en el carrito
        And el usuario remueve todos los productos del carrito
        Then el carrito está vacío