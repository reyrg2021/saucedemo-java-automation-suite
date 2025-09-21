# language: en
@error-user-dedicated @error @e2e
Feature: Tests específicos para error_user
  Como QA automation engineer
  Quiero verificar el comportamiento específico del error_user
  Para validar que la aplicación maneja correctamente los errores conocidos

  Background:
    Given que el usuario está en la página de login de Saucedemo

  @error-login @smoke
  Scenario: Login exitoso con error_user - funcionalidad básica operativa
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And el título de la página es "Products"
    And el usuario puede ver exactamente 6 productos

  @error-sorting @sorting @bug
  Scenario: Error en ordenamiento con error_user - lista desplegable no funciona
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Verificar que el ordenamiento genera errores
    When el usuario intenta cambiar el ordenamiento
    Then aparece un error al ordenar los productos
    
    # O el ordenamiento simplemente no funciona
    When el usuario selecciona la opción de ordenamiento "Name (Z to A)"
    And el usuario espera 2 segundos
    Then el ordenamiento no funciona correctamente
    
    When el usuario selecciona la opción de ordenamiento "Price (low to high)"
    And el usuario espera 2 segundos
    Then el ordenamiento no funciona correctamente

  @error-checkout-bug @checkout-bug @bug
  Scenario: Bug del campo Last Name en checkout con error_user
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar producto y proceder al checkout
    When el usuario agrega el producto número 1 al carrito
    And el usuario procede al checkout
    Then el usuario está en la página de información del checkout
    
    # Verificar el bug del campo Last Name (igual que problem_user)
    When el usuario intenta llenar el formulario con problem_user
    Then el campo Last Name redirige al campo First Name
    And el usuario debe usar un workaround para completar el formulario
    
    # Continuar con el checkout para verificar que funciona con workaround
    When el usuario hace click en Continue
    Then el usuario está en la página de resumen del checkout

  @error-cart-functional @cart-management
  Scenario: Gestión de carrito funcional con error_user
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # La funcionalidad de carrito debe funcionar normalmente
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    And el usuario agrega el producto número 3 al carrito
    Then el contador del carrito muestra 3 items
    
    # Navegar al carrito
    When el usuario hace click en el carrito
    Then el usuario está en la página del carrito
    And el carrito contiene 3 productos
    
    # Remover productos debe funcionar
    When el usuario remueve todos los productos del carrito
    Then el carrito está vacío

  @error-purchase-functional @e2e @happy-path
  Scenario: Compra completa funcional con error_user - usando workaround
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar productos al carrito
    When el usuario agrega el producto "Sauce Labs Backpack" al carrito
    And el usuario agrega el producto "Sauce Labs Bike Light" al carrito
    Then el contador del carrito muestra 2 items
    
    # Proceder al checkout
    When el usuario hace click en el carrito
    Then el usuario está en la página del carrito
    And el carrito contiene 2 productos
    
    When el usuario hace click en Checkout
    Then el usuario está en la página de información del checkout
    
    # Usar workaround para el bug del formulario
    When el usuario completa el formulario con nombre "Error", apellido "User" y código postal "12345"
    And el usuario hace click en Continue
    Then el usuario está en la página de resumen del checkout
    And el resumen muestra 2 productos
    And el subtotal es la suma correcta de los 2 productos
    And el tax es aproximadamente 8% del subtotal
    And el total es exactamente subtotal + tax
    
    # Finalizar compra
    When el usuario hace click en Finish
    Then el usuario está en la página de confirmación
    And el usuario ve el mensaje "Thank you for your order!"
    And el usuario ve la imagen del pony express

  @error-navigation @navigation
  Scenario: Navegación del menú lateral con error_user
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar productos
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    Then el contador del carrito muestra 2 items
    
    # Usar Reset App State (debe funcionar)
    When el usuario hace click en Reset App State
    And el usuario espera 2 segundos
    Then el contador del carrito muestra 0 items
    
    # Navegación All Items
    When el usuario hace click en All Items
    Then el usuario está en la página de inventario
    
    # Logout debe funcionar
    When el usuario hace click en Logout
    Then el usuario está en la página de login

  @error-specific-sorting @sorting @bug
  Scenario: Análisis detallado de errores de ordenamiento con error_user
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Verificar estado inicial
    When tomar screenshot con nombre "error_user_initial_state"
    
    # Intentar diferentes ordenamientos que deberían fallar
    When el usuario intenta ordenar los productos
    Then ocurre un error en el ordenamiento
    
    # Documentar con screenshots los errores
    When el usuario selecciona la opción de ordenamiento "Name (A to Z)"
    And el usuario espera 2 segundos
    And tomar screenshot con nombre "error_user_sort_attempt_name_az"
    
    When el usuario selecciona la opción de ordenamiento "Price (low to high)"
    And el usuario espera 2 segundos
    And tomar screenshot con nombre "error_user_sort_attempt_price_low"
    Then el ordenamiento no funciona correctamente

  @error-checkout-validations @checkout-validations
  Scenario: Validaciones de checkout con bug del formulario
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar producto y proceder al checkout
    When el usuario agrega el producto número 1 al carrito
    And el usuario procede al checkout
    Then el usuario está en la página de información del checkout
    
    # Las validaciones básicas deben funcionar
    When el usuario hace click en Continue sin llenar el formulario
    Then aparece un error indicando que First Name es requerido
    
    # Verificar el bug específico del Last Name
    When el usuario ingresa solo el nombre "Error"
    And el usuario hace click en Continue
    Then aparece un error indicando que Last Name es requerido
    
    # Pero el campo Last Name tiene el bug
    Then el campo Last Name tiene el mismo bug que problem_user
    
    # Cancelar y regresar
    When el usuario hace click en Cancel
    Then el usuario regresa al carrito

  @error-mixed-products @inventory @purchase
  Scenario: Compra con productos mixtos usando error_user
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Intentar ordenar (fallará) pero continuar con la compra
    When el usuario intenta cambiar el ordenamiento
    # No hacer assertion aquí, solo documentar que falla
    
    # Agregar productos sin ordenar
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 3 al carrito
    And el usuario agrega el producto número 5 al carrito
    Then el contador del carrito muestra 3 items
    
    # Verificar en el carrito
    When el usuario hace click en el carrito
    Then el carrito contiene 3 productos
    And el total del carrito es correcto

  @error-form-workaround @checkout-bug
  Scenario: Demostración del workaround para el bug del formulario
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar producto
    When el usuario agrega el producto "Sauce Labs Fleece Jacket" al carrito
    And el usuario procede al checkout
    Then el usuario está en la página de información del checkout
    
    # Demostrar el bug
    When el usuario ingresa solo el nombre "Test"
    And el usuario ingresa el apellido "ErrorUser"
    # El apellido irá al campo de nombre debido al bug
    Then el campo Last Name redirige al campo First Name
    
    # Aplicar workaround usando JavaScript
    And el usuario debe usar un workaround para completar el formulario
    
    # Verificar que el workaround funcionó
    When el usuario hace click en Continue
    Then el usuario está en la página de resumen del checkout
    And el resumen muestra 1 productos

  @error-stress-test @stress-test
  Scenario: Test de resistencia con errores conocidos
    When el usuario ingresa el username "error_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Intentar múltiples ordenamientos (todos fallarán)
    When el usuario intenta cambiar el ordenamiento
    And el usuario espera 1 segundos
    When el usuario intenta cambiar el ordenamiento
    And el usuario espera 1 segundos
    When el usuario intenta cambiar el ordenamiento
    # Errores esperados, no hacer assertions
    
    # Continuar con funcionalidad que sí trabaja
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    And el usuario agrega el producto número 3 al carrito
    Then el contador del carrito muestra 3 items
    
    # Remover y agregar repetidamente
    When el usuario remueve el producto número 1 del carrito
    And el usuario agrega el producto número 4 al carrito
    And el usuario remueve el producto número 2 del carrito
    Then el contador del carrito muestra 2 items
    
    # Reset y continuar
    When el usuario hace click en Reset App State
    And el usuario espera 2 segundos
    Then el contador del carrito muestra 0 items