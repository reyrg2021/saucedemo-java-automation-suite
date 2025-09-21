@smoke-only @not-requiere-login
Feature: Test básico de smoke
    Como desarrollador
    Quiero verificar que las funciones básicas funcionan
    Para poder corregir errores uno a la vez

    Background: 
        Given que el usuario está en la página de login de Saucedemo 

    @login-basic
    Scenario: Login básico funciona
        When el usuario ingresa el username "standard_user" 
        And  el usuario ingresa la contraseña "secret_sauce"
        And  el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inventario

    @add-cart-basic  
    Scenario: Agregar un producto al carrito
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce" 
        And el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inventario
        
        # AGREGAR ESTAS LÍNEAS PARA DEBUG:
        When imprimir información de debug
        
        When el usuario agrega el producto número 1 al carrito
        
        # AGREGAR MÁS DEBUG DESPUÉS DEL CLICK:
        When imprimir información de debug
        And pausar la ejecución
        
        Then el contador del carrito muestra 1 items