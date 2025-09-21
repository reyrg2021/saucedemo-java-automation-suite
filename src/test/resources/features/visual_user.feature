# language: en
@visual-user-dedicated @visual @e2e
Feature: Tests específicos para visual_user
  Como QA automation engineer
  Quiero verificar el comportamiento específico del visual_user
  Para validar que la aplicación maneja correctamente los problemas visuales

  Background:
    Given que el usuario está en la página de login de Saucedemo

  @visual-login @smoke
  Scenario: Login exitoso con visual_user - funcionalidad básica operativa
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And el título de la página es "Products"
    And existen problemas visuales en la página

  @visual-sorting-broken @sorting @bug
  Scenario: Ordenamiento no funciona correctamente con visual_user
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And el usuario puede ver exactamente 6 productos
    
    # Verificar que el ordenamiento no funciona como debería
    When el usuario selecciona la opción de ordenamiento "Name (Z to A)"
    And el usuario espera 2 segundos
    Then el ordenamiento no funciona correctamente
    
    When el usuario selecciona la opción de ordenamiento "Price (low to high)"
    And el usuario espera 2 segundos
    Then el ordenamiento no funciona correctamente
    
    When el usuario selecciona la opción de ordenamiento "Price (high to low)"
    And el usuario espera 2 segundos
    Then el ordenamiento no funciona correctamente

  @visual-image-bug @bug @visual
  Scenario: Imagen del perro siempre permanece primera con visual_user
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Sin importar el ordenamiento, la primera imagen es siempre la misma
    When el usuario selecciona la opción de ordenamiento "Name (Z to A)"
    And el usuario espera 2 segundos
    Then la imagen del perro siempre permanece primera
    
    When el usuario selecciona la opción de ordenamiento "Price (low to high)"
    And el usuario espera 2 segundos
    Then la imagen del perro siempre permanece primera

  @visual-purchase-functional @e2e @happy-path
  Scenario: Compra completa funcional a pesar de problemas visuales
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And hay problemas visuales evidentes
    
    # A pesar de los problemas visuales, la funcionalidad básica debe funcionar
    When el usuario completa una compra a pesar de los problemas visuales
    Then la funcionalidad básica sigue operativa
    And el usuario está en la página de confirmación
    And el usuario ve el mensaje "Thank you for your order!"

  @visual-cart-functional @cart-management
  Scenario: Gestión de carrito funcional con problemas visuales
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And existen problemas visuales en la página
    
    # La funcionalidad de carrito debe funcionar a pesar de problemas visuales
    When el usuario agrega el producto número 1 al carrito
    And el usuario espera 1 segundos
    And el usuario agrega el producto número 2 al carrito
    And el usuario espera 1 segundos
    Then el contador del carrito muestra 2 items
    
    # Navegar al carrito
    When el usuario hace click en el carrito
    Then el usuario está en la página del carrito
    And el carrito contiene 2 productos
    
    # Remover productos
    When el usuario remueve todos los productos del carrito
    Then el carrito está vacío

  @visual-checkout-functional @checkout-validations
  Scenario: Checkout funcional con problemas visuales
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar producto y proceder al checkout
    When el usuario agrega el producto número 1 al carrito
    And el usuario procede al checkout
    Then el usuario está en la página de información del checkout
    
    # Las validaciones deben funcionar a pesar de problemas visuales
    When el usuario hace click en Continue sin llenar el formulario
    Then aparece un error indicando que First Name es requerido
    
    # Completar formulario correctamente
    When el usuario completa el formulario con nombre "Visual", apellido "User" y código postal "54321"
    And el usuario hace click en Continue
    Then el usuario está en la página de resumen del checkout
    And el resumen muestra 1 productos

  @visual-navigation @navigation
  Scenario: Navegación del menú lateral con problemas visuales
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And hay problemas visuales evidentes
    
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

  @visual-multiple-products @inventory
  Scenario: Agregar múltiples productos con problemas visuales
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Funcionalidad básica debe trabajar
    When el usuario agrega todos los productos disponibles al carrito
    Then el contador del carrito muestra 6 items
    
    # Verificar en el carrito
    When el usuario hace click en el carrito
    Then el carrito contiene 6 productos
    And el total del carrito es correcto

  @visual-sorting-detailed @sorting @bug
  Scenario: Análisis detallado de problemas de ordenamiento
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Verificar estado inicial
    When tomar screenshot con nombre "visual_user_initial_state"
    
    # Intentar diferentes ordenamientos
    When el usuario selecciona la opción de ordenamiento "Name (A to Z)"
    And el usuario espera 2 segundos
    And tomar screenshot con nombre "visual_user_sort_name_az"
    Then el ordenamiento no funciona correctamente
    
    When el usuario selecciona la opción de ordenamiento "Name (Z to A)"
    And el usuario espera 2 segundos
    And tomar screenshot con nombre "visual_user_sort_name_za"
    Then el ordenamiento no funciona correctamente
    And la imagen del perro siempre permanece primera
    
    When el usuario selecciona la opción de ordenamiento "Price (low to high)"
    And el usuario espera 2 segundos
    And tomar screenshot con nombre "visual_user_sort_price_low"
    Then el ordenamiento no funciona correctamente
    
    When el usuario selecciona la opción de ordenamiento "Price (high to low)"
    And el usuario espera 2 segundos
    And tomar screenshot con nombre "visual_user_sort_price_high"
    Then el ordenamiento no funciona correctamente

  @visual-e2e-complete @e2e @purchase
  Scenario: Flujo E2E completo con visual_user - funcionalidad sobre apariencia
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And existen problemas visuales en la página
    
    # Agregar productos variados
    When el usuario agrega el producto más caro al carrito
    And el usuario agrega el producto más barato al carrito
    Then el contador del carrito muestra 2 items
    
    # Proceder al checkout completo
    When el usuario hace click en el carrito
    Then el usuario está en la página del carrito
    And el carrito contiene 2 productos
    
    When el usuario hace click en Checkout
    Then el usuario está en la página de información del checkout
    
    When el usuario completa el formulario con nombre "Visual", apellido "TestUser" y código postal "12345"
    And el usuario hace click en Continue
    Then el usuario está en la página de resumen del checkout
    And el resumen muestra 2 productos
    And el subtotal es la suma correcta de los 2 productos
    And el tax es aproximadamente 8% del subtotal
    And el total es exactamente subtotal + tax
    
    When el usuario hace click en Finish
    Then el usuario está en la página de confirmación
    And el usuario ve el mensaje "Thank you for your order!"
    And el usuario ve la imagen del pony express
    
    When el usuario hace click en Back Home
    Then el usuario está en la página de inventario

  @visual-stress-test @stress-test
  Scenario: Test de resistencia con problemas visuales
    When el usuario ingresa el username "visual_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Ciclo de agregar y remover productos múltiples veces
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    And el usuario agrega el producto número 3 al carrito
    Then el contador del carrito muestra 3 items
    
    # Remover desde inventario
    When el usuario remueve el producto número 1 del carrito
    And el usuario remueve el producto número 2 del carrito
    Then el contador del carrito muestra 1 items
    
    # Intentar múltiples ordenamientos consecutivos
    When el usuario selecciona la opción de ordenamiento "Name (A to Z)"
    And el usuario espera 1 segundos
    And el usuario selecciona la opción de ordenamiento "Price (high to low)"
    And el usuario espera 1 segundos
    And el usuario selecciona la opción de ordenamiento "Name (Z to A)"
    And el usuario espera 1 segundos
    Then el ordenamiento no funciona correctamente
    
    # Navegar entre páginas múltiples veces
    When el usuario hace click en el carrito
    And el usuario hace click en Continue Shopping
    And el usuario hace click en el carrito
    And el usuario hace click en Continue Shopping
    Then el usuario está en la página de inventario