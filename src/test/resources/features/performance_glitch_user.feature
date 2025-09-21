# language: en
@performance-glitch-user-dedicated @performance @e2e
Feature: Tests específicos para performance_glitch_user
  Como QA automation engineer
  Quiero verificar el comportamiento específico del performance_glitch_user
  Para validar que la aplicación maneja correctamente los problemas de performance

  Background:
    Given que el usuario está en la página de login de Saucedemo

  @performance-login @smoke
  Scenario: Login con performance_glitch_user - verificar lentitud
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión con medición de tiempo
    Then el usuario está en la página de inventario
    And el tiempo de login excede 2 segundos
    And el título de la página es "Products"

  @performance-navigation @inventory
  Scenario: Navegación lenta entre páginas con performance_glitch_user
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    And el usuario espera 3 segundos
    And el usuario agrega el producto número 1 al carrito
    And el usuario navega al carrito con medición de tiempo
    Then el usuario está en la página del carrito
    And el carrito contiene 1 producto
    When el usuario procede al checkout con medición de tiempo
    Then el usuario está en la página de información del checkout
    And cada navegación es notablemente lenta

  @performance-actions @add-to-cart
  Scenario: Acciones lentas de agregar productos al carrito
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    And el usuario espera 3 segundos
    And el usuario agrega productos al carrito con medición de tiempo
    Then el contador del carrito muestra 3 items
    And cada acción toma más de 1 segundo

  @performance-checkout @e2e @happy-path
  Scenario: Compra completa con performance_glitch_user - flujo lento pero funcional
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    And el usuario espera 3 segundos
    Then el usuario está en la página de inventario
    
    # Agregar productos al carrito (lento)
    When el usuario agrega el producto número 1 al carrito
    And el usuario espera 2 segundos
    And el usuario agrega el producto número 2 al carrito
    And el usuario espera 2 segundos
    Then el contador del carrito muestra 2 items
    
    # Navegación al carrito (lenta)
    When el usuario hace click en el carrito
    And el usuario espera 3 segundos
    Then el usuario está en la página del carrito
    And el carrito contiene 2 productos
    
    # Checkout (lento)
    When el usuario hace click en Checkout
    And el usuario espera 3 segundos
    Then el usuario está en la página de información del checkout
    
    # Llenar formulario
    When el usuario completa el formulario con nombre "John", apellido "Doe" y código postal "12345"
    And el usuario hace click en Continue
    And el usuario espera 3 segundos
    Then el usuario está en la página de resumen del checkout
    And el resumen muestra 2 productos
    And el subtotal es la suma correcta de los 2 productos
    And el tax es aproximadamente 8% del subtotal
    And el total es exactamente subtotal + tax
    
    # Finalizar compra
    When el usuario hace click en Finish
    And el usuario espera 5 segundos
    Then el usuario está en la página de confirmación
    And el usuario ve el mensaje "Thank you for your order!"
    And el usuario ve la imagen del pony express

  @performance-sorting @sorting
  Scenario: Ordenamiento funcional pero lento con performance_glitch_user
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    And el usuario espera 3 segundos
    Then el usuario está en la página de inventario
    And el usuario puede ver exactamente 6 productos
    
    # Verificar que el ordenamiento funciona pero es lento
    When el usuario selecciona la opción de ordenamiento "Name (Z to A)"
    And el usuario espera 3 segundos
    Then los productos están ordenados por "nombre descendente"
    
    When el usuario selecciona la opción de ordenamiento "Price (low to high)"
    And el usuario espera 3 segundos
    Then los productos están ordenados por "precio ascendente"
    
    When el usuario selecciona la opción de ordenamiento "Price (high to low)"
    And el usuario espera 3 segundos
    Then los productos están ordenados por "precio descendente"

  @performance-cart-management @cart-management
  Scenario: Gestión de carrito lenta pero funcional
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    And el usuario espera 3 segundos
    Then el usuario está en la página de inventario
    
    # Agregar múltiples productos (cada acción es lenta)
    When el usuario agrega todos los productos disponibles al carrito
    And el usuario espera 5 segundos
    Then el contador del carrito muestra 6 items
    
    # Ir al carrito
    When el usuario hace click en el carrito
    And el usuario espera 3 segundos
    Then el usuario está en la página del carrito
    And el carrito contiene 6 productos
    
    # Remover productos (también lento)
    When el usuario remueve todos los productos del carrito
    And el usuario espera 3 segundos
    Then el carrito está vacío
    And aparece el mensaje de carrito vacío

  @performance-mixed @inventory @purchase
  Scenario: Mezcla de productos caros y baratos con performance_glitch_user
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    And el usuario espera 3 segundos
    Then el usuario está en la página de inventario
    
    # Agregar producto más caro
    When el usuario agrega el producto más caro al carrito
    And el usuario espera 2 segundos
    
    # Agregar producto más barato
    When el usuario agrega el producto más barato al carrito
    And el usuario espera 2 segundos
    
    # Agregar producto de precio medio
    When el usuario agrega un producto de precio medio al carrito
    And el usuario espera 2 segundos
    
    Then el contador del carrito muestra 3 items
    
    # Verificar en el carrito
    When el usuario hace click en el carrito
    And el usuario espera 3 segundos
    Then el carrito contiene 3 productos
    And el total del carrito es correcto

  @performance-menu @navigation
  Scenario: Navegación del menú lateral lenta con performance_glitch_user
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    And el usuario espera 3 segundos
    Then el usuario está en la página de inventario
    
    # Agregar un producto
    When el usuario agrega el producto número 1 al carrito
    And el usuario espera 2 segundos
    Then el contador del carrito muestra 1 items
    
    # Usar Reset App State (lento)
    When el usuario hace click en Reset App State
    And el usuario espera 5 segundos
    Then el contador del carrito muestra 0 items
    
    # Logout lento
    When el usuario hace click en Logout
    And el usuario espera 3 segundos
    Then el usuario está en la página de login

  @performance-stress @stress-test
  Scenario: Test de estrés - múltiples acciones con performance_glitch_user
    When el usuario ingresa el username "performance_glitch_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    And el usuario espera 3 segundos
    Then el usuario está en la página de inventario
    
    # Ciclo de agregar y remover productos (simular uso intensivo)
    When el usuario agrega el producto número 1 al carrito
    And el usuario espera 2 segundos
    And el usuario agrega el producto número 2 al carrito
    And el usuario espera 2 segundos
    And el usuario agrega el producto número 3 al carrito
    And el usuario espera 2 segundos
    Then el contador del carrito muestra 3 items
    
    # Remover desde inventario
    When el usuario remueve el producto número 1 del carrito
    And el usuario espera 2 segundos
    And el usuario remueve el producto número 2 del carrito
    And el usuario espera 2 segundos
    Then el contador del carrito muestra 1 items
    
    # Ordenar productos (lento)
    When el usuario selecciona la opción de ordenamiento "Name (A to Z)"
    And el usuario espera 3 segundos
    And el usuario selecciona la opción de ordenamiento "Price (high to low)"
    And el usuario espera 3 segundos
    Then los productos están ordenados por "precio descendente"