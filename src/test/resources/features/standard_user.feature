@standard-user-dedicated @not-requiere-login
Feature: Tests completos para standard_user
    Como QA tester  
    Quiero verificar toda la funcionalidad con standard_user
    Para asegurar que el usuario estándar funciona correctamente

    Background:
        Given que el usuario está en la página de login de Saucedemo

    @smoke @e2e @happy-path
    Scenario: Compra completa exitosa con dos productos
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inventario
        
        When el usuario agrega el producto "Sauce Labs Backpack" al carrito
        And el usuario agrega el producto "Sauce Labs Bike Light" al carrito
        Then el contador del carrito muestra 2 items
        
        When el usuario hace click en el carrito
        Then el usuario está en la página del carrito
        And el carrito contiene 2 productos
        And el producto "Sauce Labs Backpack" está en el carrito con precio "$29.99"
        And el producto "Sauce Labs Bike Light" está en el carrito con precio "$9.99"
        
        When el usuario hace click en Checkout
        Then el usuario está en la página de información del checkout
        
        When el usuario completa el formulario con nombre "Juan", apellido "Pérez" y código postal "12345"
        And el usuario hace click en Continue
        Then el usuario está en la página de resumen del checkout
        And el resumen muestra 2 productos
        And el subtotal es correcto
        And el tax es calculado correctamente
        And el total es la suma del subtotal más tax
        
        When el usuario hace click en Finish
        Then el usuario está en la página de confirmación
        And el usuario ve el mensaje "Thank you for your order!"
        And el usuario ve la imagen del pony express
        
        When el usuario hace click en Back Home
        Then el usuario está en la página de inventario

    @e2e @single-product
    Scenario: Compra exitosa con un solo producto
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        
        When el usuario agrega el producto "Sauce Labs Backpack" al carrito
        And el usuario procede al checkout
        And el usuario completa el formulario con nombre "Ana", apellido "García" y código postal "54321"
        And el usuario hace click en Continue
        And el usuario hace click en Finish
        Then el usuario está en la página de confirmación

    @cart-management @standard-user
    Scenario: Gestión completa del carrito
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        
        When el usuario agrega todos los productos disponibles al carrito
        Then el contador del carrito muestra 6 items
        
        # Remover desde inventario ANTES de ir al carrito
        When el usuario remueve 3 productos desde la página de inventario
        Then el contador del carrito muestra 3 items
        
        # Ahora ir al carrito y remover el resto
        When el usuario hace click en el carrito
        And el usuario remueve todos los productos del carrito
        Then el carrito está vacío

    @sorting @standard-user
    Scenario: Verificar ordenamiento funciona correctamente
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        
        When el usuario selecciona la opción de ordenamiento "Name (A to Z)"
        Then los productos están ordenados por "nombre ascendente"
        
        When el usuario selecciona la opción de ordenamiento "Price (low to high)"
        Then los productos están ordenados por "precio ascendente"