@checkout-start @not-requiere-login
Feature: Iniciar proceso de checkout
    Como usuario con productos en el carrito
    Quiero iniciar el proceso de checkout
    Para proceder a completar mi compra

    Background:
        Given que el usuario está en la página de login de Saucedemo
        When el usuario ingresa el username "standard_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login

    @smoke @standard-user @checkout-navigation
    Scenario: Navegar del carrito al formulario de checkout
        When el usuario agrega el producto "Sauce Labs Backpack" al carrito
        And el usuario hace click en el carrito
        And el usuario hace click en Checkout
        Then el usuario está en la página de información del checkout
        And el título de la página es "Checkout: Your Information"

    @standard-user @checkout-form-basic
    Scenario: Completar formulario de checkout correctamente
        When el usuario agrega un producto al carrito
        And el usuario hace click en el carrito
        And el usuario hace click en Checkout
        When el usuario completa el formulario con nombre "Juan", apellido "Pérez" y código postal "12345"
        And el usuario hace click en Continue
        Then el usuario está en la página de resumen del checkout

    @standard-user @checkout-validations
    Scenario: Validar campo First Name requerido
        When el usuario agrega un producto al carrito
        And el usuario procede al checkout
        When el usuario hace click en Continue sin llenar el formulario
        Then aparece un error indicando que First Name es requerido

    @standard-user @checkout-validations
    Scenario: Validar campo Last Name requerido  
        When el usuario agrega un producto al carrito
        And el usuario procede al checkout
        When el usuario ingresa solo el nombre "Juan"
        And el usuario hace click en Continue
        Then aparece un error indicando que Last Name es requerido

    @standard-user @checkout-validations
    Scenario: Validar campo Postal Code requerido
        When el usuario agrega un producto al carrito
        And el usuario procede al checkout
        When el usuario ingresa solo el nombre "Juan"
        And el usuario ingresa el apellido "Pérez"
        And el usuario hace click en Continue
        Then aparece un error indicando que Postal Code es requerido

    @standard-user @checkout-cancel
    Scenario: Cancelar checkout y regresar al carrito
        When el usuario agrega 2 productos al carrito
        And el usuario hace click en el carrito
        And el usuario hace click en Checkout
        When el usuario hace click en Cancel
        Then el usuario regresa al carrito
        And el carrito contiene 2 productos