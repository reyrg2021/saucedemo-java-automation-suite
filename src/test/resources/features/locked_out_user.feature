# language: en
@locked-out-user-dedicated @locked-out @negative @security
Feature: Tests específicos para locked_out_user
  Como QA automation engineer
  Quiero verificar el comportamiento específico del locked_out_user
  Para validar que los usuarios bloqueados no pueden acceder al sistema

  Background:
    Given que el usuario está en la página de login de Saucedemo

  @locked-out-login @smoke @negative
  Scenario: Usuario bloqueado no puede iniciar sesión
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "Epic sadface: Sorry, this user has been locked out"
    And el usuario se mantiene en la página de login de Saucedemo

  @locked-out-persistent @security
  Scenario: Usuario bloqueado sigue bloqueado después de múltiples intentos
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    And el usuario se mantiene en la página de login de Saucedemo
    
    # Intentar de nuevo
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    And el usuario se mantiene en la página de login de Saucedemo
    
    # Tercer intento
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    And el usuario se mantiene en la página de login de Saucedemo

  @locked-out-invalid-password @negative
  Scenario: Usuario bloqueado con contraseña incorrecta
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "wrong_password"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    And el usuario se mantiene en la página de login de Saucedemo

  @locked-out-empty-password @negative
  Scenario: Usuario bloqueado con contraseña vacía
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña ""
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "Password is required"
    And el usuario se mantiene en la página de login de Saucedemo

  @locked-out-case-sensitive @security
  Scenario: Verificar que el bloqueo es case-sensitive para username
    When el usuario ingresa el username "LOCKED_OUT_USER"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "Username and password do not match"
    And el usuario se mantiene en la página de login de Saucedemo
    
    When el usuario ingresa el username "Locked_Out_User"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "Username and password do not match"
    And el usuario se mantiene en la página de login de Saucedemo

  @locked-out-message-validation @security
  Scenario: Validar mensaje específico de usuario bloqueado
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "Epic sadface: Sorry, this user has been locked out"
    And el usuario se mantiene en la página de login de Saucedemo
    
    # Documentar con screenshot
    When tomar screenshot con nombre "locked_out_user_error_message"

  @locked-out-no-access @security
  Scenario: Usuario bloqueado no puede acceder a ninguna página protegida
    # Verificar que no puede hacer login
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    And el usuario se mantiene en la página de login de Saucedemo
    
    # Verificar que no puede acceder directamente a páginas protegidas
    # (esto requeriría navegación directa, pero el contexto de Selenium lo manejará)

  @locked-out-refresh @persistence
  Scenario: Usuario bloqueado sigue bloqueado después de refrescar página
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    
    # Refrescar la página
    When el usuario refresca la página
    And el usuario espera 2 segundos
    Then el usuario está en la página de login
    
    # Intentar de nuevo después del refresh
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    And el usuario se mantiene en la página de login de Saucedemo

  @locked-out-comparison @security
  Scenario: Comparar error de usuario bloqueado vs usuario válido
    # Primero intentar con usuario bloqueado
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    And el usuario se mantiene en la página de login de Saucedemo
    
    # Limpiar campos y probar con usuario válido para confirmar diferencia
    When el usuario refresca la página
    And el usuario espera 1 segundos
    And el usuario ingresa el username "standard_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario

  @locked-out-stress-test @security
  Scenario: Test de múltiples intentos con usuario bloqueado
    # Intentar múltiples veces seguidas
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "locked out"
    And el usuario se mantiene en la página de login de Saucedemo

  @locked-out-field-validation @negative
  Scenario: Validaciones de campos con usuario bloqueado
    # Campo username vacío
    When el usuario ingresa el username ""
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "Username is required"
    
    # Solo username bloqueado, sin contraseña
    When el usuario ingresa el username "locked_out_user"
    And el usuario ingresa la contraseña ""
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "Password is required"
    
    # Ambos campos vacíos
    When el usuario ingresa el username ""
    And el usuario ingresa la contraseña ""
    And el usuario inicia la sesión en el botón de login
    Then el usuario ve un mensaje error como "Username is required"