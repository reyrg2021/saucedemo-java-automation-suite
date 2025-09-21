@complete-purchase @not-requiere-login
Feature: Compra completa simple
    Como usuario del sistema
    Quiero completar una compra completa de principio a fin
    Para validar que todo el flujo funciona correctamente

    Background:
        Given que el usuario está en la página de login de Saucedemo

    @smoke @standard-user @e2e-simple @happy-path
    Scenario: Compra exitosa completa con un producto
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inventario
        
        When el usuario agrega el producto "Sauce Labs Backpack" al carrito
        Then el contador del carrito muestra 1 items
        
        When el usuario hace click en el carrito
        Then el usuario está en la página del carrito
        And el carrito contiene 1 producto
        
        When el usuario hace click en Checkout
        Then el usuario está en la página de información del checkout
        
        When el usuario completa el formulario con nombre "Juan", apellido "Pérez" y código postal "12345"
        And el usuario hace click en Continue
        Then el usuario está en la página de resumen del checkout
        And el resumen muestra 1 productos
        
        When el usuario hace click en Finish
        Then el usuario está en la página de confirmación
        And el usuario ve el mensaje "Thank you for your order!"
        
        When el usuario hace click en Back Home
        Then el usuario está en la página de inventario

    @standard-user @e2e-multiple
    Scenario: Compra exitosa con múltiples productos
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        
        When el usuario agrega el producto "Sauce Labs Backpack" al carrito
        And el usuario agrega el producto "Sauce Labs Bike Light" al carrito
        Then el contador del carrito muestra 2 items
        
        When el usuario procede al checkout
        And el usuario completa el formulario con nombre "Ana", apellido "García" y código postal "54321"
        And el usuario hace click en Continue
        Then el resumen muestra 2 productos
        And el subtotal es correcto
        And el total es la suma del subtotal más tax
        
        When el usuario hace click en Finish
        Then el usuario está en la página de confirmación