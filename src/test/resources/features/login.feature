@login-saucedemo @not-requiere-login
Feature: Funcionalidad de login
    Como usuario del sistema
    Quiero poder iniciar sesión en el sitio de Saucedemo 
    Para acceder a las funcionalidades protegidas

    Background: 
        Given que el usuario está en la página de login de Saucedemo 

    Scenario: Usuario existente inicia sesión con credenciales válidas
        When el usuario ingresa el username "standard_user" 
        And  el usuario ingresa la contraseña "secret_sauce"
        And  el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inicio de Saucedemo
    
    Scenario: Usuario existente inicia sesión con credenciales inválidas
        When el usuario ingresa el username "standard_user" 
        And  el usuario ingresa la contraseña ""
        And  el usuario inicia la sesión en el botón de login
        Then el usuario ve un mensaje error como "Password is required"
        And  el usuario se mantiene en la página de login de Saucedemo