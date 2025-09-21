# language: en
@problem-user-dedicated @problem @bug @e2e
Feature: Tests específicos para problem_user
  Como QA automation engineer
  Quiero verificar el comportamiento específico del problem_user
  Para validar todos los bugs conocidos y limitaciones de este usuario

  Background:
    Given que el usuario está en la página de login de Saucedemo

  @problem-login @smoke
  Scenario: Login exitoso con problem_user - verificar estado inicial
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And el título de la página es "Products"
    And el usuario puede ver exactamente 6 productos
    And todas las imágenes de productos son idénticas

  @problem-images @visual @bug
  Scenario: Verificar bug de imágenes idénticas con problem_user
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And todas las imágenes de productos son idénticas
    
    # Tomar screenshots para documentar el bug
    When tomar screenshot con nombre "problem_user_identical_images"
    
    # Verificar que sin importar el ordenamiento, las imágenes siguen iguales
    When el usuario selecciona la opción de ordenamiento "Name (Z to A)"
    And el usuario espera 2 segundos
    And tomar screenshot con nombre "problem_user_images_after_sort"
    Then todas las imágenes de productos son idénticas

  @problem-add-cart-limited @add-to-cart @bug
  Scenario: Solo productos específicos pueden agregarse al carrito
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Verificar que solo ciertos productos son agregables
    Then solo 3 productos pueden ser agregados al carrito
    And los productos agregables son los índices 0, 1 y 4
    
    # Intentar agregar todos los productos
    When el usuario intenta agregar el producto en posición 1 al carrito
    And el usuario intenta agregar el producto en posición 2 al carrito
    And el usuario intenta agregar el producto en posición 3 al carrito
    And el usuario intenta agregar el producto en posición 4 al carrito
    And el usuario intenta agregar el producto en posición 5 al carrito
    And el usuario intenta agregar el producto en posición 6 al carrito
    
    # Solo productos 1, 2 y 5 deberían estar en el carrito
    Then solo los productos en posiciones 1, 2 y 5 estÃ¡n en el carrito

  @problem-remove-bug @cart-management @bug
  Scenario: No se pueden remover productos desde el catálogo
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar productos que sí se pueden agregar
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    Then el contador del carrito muestra 2 items
    
    # Intentar remover desde el catálogo (no debería funcionar)
    Then no se pueden remover productos desde el catálogo
    
    # Pero sí se puede remover desde el carrito
    When el usuario hace click en el carrito
    Then el usuario está en la página del carrito
    And el usuario puede remover productos desde el carrito

  @problem-checkout-bug @checkout-bug @bug
  Scenario: Bug del campo Last Name en checkout con problem_user
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar producto que funciona
    When el usuario agrega el producto número 1 al carrito
    And el usuario procede al checkout
    Then el usuario está en la página de información del checkout
    
    # Verificar el bug del campo Last Name
    When el usuario intenta llenar el formulario con problem_user
    Then el campo Last Name redirige al campo First Name
    And el usuario debe usar un workaround para completar el formulario
    
    # Continuar con el checkout
    When el usuario hace click en Continue
    Then el usuario está en la página de resumen del checkout

  @problem-sorting-broken @sorting @bug
  Scenario: Ordenamiento no funciona con problem_user
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Verificar que el ordenamiento no funciona
    When el usuario intenta cambiar el ordenamiento
    Then el ordenamiento de productos no funciona correctamente
    
    # Intentar diferentes opciones de ordenamiento
    When el usuario selecciona la opción de ordenamiento "Name (Z to A)"
    And el usuario espera 2 segundos
    Then el ordenamiento de productos no funciona correctamente
    
    When el usuario selecciona la opción de ordenamiento "Price (low to high)"
    And el usuario espera 2 segundos
    Then el ordenamiento de productos no funciona correctamente

  @problem-purchase-limited @e2e @purchase
  Scenario: Compra completa con productos limitados usando problem_user
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And todas las imágenes de productos son idénticas
    
    # Solo agregar productos que funcionan (posiciones 1 y 2)
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    Then el contador del carrito muestra 2 items
    
    # Proceder al checkout
    When el usuario hace click en el carrito
    Then el usuario está en la página del carrito
    And el carrito contiene 2 productos
    
    # No se puede remover desde inventario, pero sí desde carrito
    And el usuario puede remover productos desde el carrito
    
    # Continuar con checkout usando workaround
    When el usuario hace click en Checkout
    Then el usuario está en la página de información del checkout
    
    # Usar workaround para el bug del formulario
    When el usuario completa el formulario con nombre "Problem", apellido "User" y código postal "54321"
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

  @problem-cart-workflow @cart-management
  Scenario: Flujo completo de gestión de carrito con limitaciones
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Intentar agregar todos, solo algunos funcionarán
    When el usuario intenta agregar el producto en posición 1 al carrito
    And el usuario intenta agregar el producto en posición 2 al carrito
    And el usuario intenta agregar el producto en posición 3 al carrito
    And el usuario intenta agregar el producto en posición 4 al carrito
    And el usuario intenta agregar el producto en posición 5 al carrito
    And el usuario intenta agregar el producto en posición 6 al carrito
    
    # Verificar qué productos están realmente en el carrito
    Then solo los productos en posiciones 1, 2 y 5 están en el carrito
    
    # Ir al carrito y gestionar productos
    When el usuario hace click en el carrito
    Then el usuario está en la página del carrito
    
    # Desde aquí sí se pueden remover
    When el usuario remueve todos los productos del carrito
    Then el carrito está vacío
    
    # Regresar y agregar de nuevo
    When el usuario hace click en Continue Shopping
    Then el usuario está en la página de inventario
    
    # Solo agregar uno que funciona
    When el usuario agrega el producto número 1 al carrito
    Then el contador del carrito muestra 1 items

  @problem-navigation @navigation
  Scenario: Navegación del menú lateral con problem_user
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Agregar productos que funcionan
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    Then el contador del carrito muestra 2 items
    
    # Reset App State (debe funcionar)
    When el usuario hace click en Reset App State
    And el usuario espera 2 segundos
    Then el contador del carrito muestra 0 items
    
    # Navegación debe funcionar normalmente
    When el usuario hace click en All Items
    Then el usuario está en la página de inventario
    
    # Logout debe funcionar
    When el usuario hace click en Logout
    Then el usuario está en la página de login

  @problem-detailed-analysis @bug @visual
  Scenario: Análisis detallado de todos los bugs de problem_user
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Documentar estado inicial
    When tomar screenshot con nombre "problem_user_initial_state"
    And todas las imágenes de productos son idénticas
    
    # Verificar productos agregables
    Then solo 3 productos pueden ser agregados al carrito
    When tomar screenshot con nombre "problem_user_addable_products"
    
    # Intentar ordenamiento (fallará)
    When el usuario intenta cambiar el ordenamiento
    And tomar screenshot con nombre "problem_user_sort_attempt"
    Then el ordenamiento de productos no funciona correctamente
    
    # Agregar productos disponibles
    When el usuario agrega el producto número 1 al carrito
    And el usuario agrega el producto número 2 al carrito
    Then el contador del carrito muestra 2 items
    
    # Documentar que remove no funciona desde inventario
    When tomar screenshot con nombre "problem_user_remove_buttons"
    Then no se pueden remover productos desde el catálogo

  @problem-stress-test @stress-test
  Scenario: Test de resistencia con múltiples bugs
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    
    # Intentar múltiples acciones que fallarán
    When el usuario intenta cambiar el ordenamiento
    And el usuario intenta cambiar el ordenamiento
    # No hacer assertions, solo documentar que fallan
    
    # Intentar agregar productos múltiples veces
    When el usuario intenta agregar el producto en posición 1 al carrito
    And el usuario intenta agregar el producto en posición 3 al carrito
    And el usuario intenta agregar el producto en posición 5 al carrito
    And el usuario intenta agregar el producto en posición 6 al carrito
    
    # Solo algunos habrán funcionado
    # Usar el carrito para gestión real
    When el usuario hace click en el carrito
    And el usuario remueve todos los productos del carrito
    Then el carrito está vacío
    
    # Reset y continuar
    When el usuario hace click en Continue Shopping
    And el usuario hace click en Reset App State
    And el usuario espera 2 segundos
    Then el contador del carrito muestra 0 items

  @problem-single-product @e2e @simple
  Scenario: Compra simple con un solo producto usando problem_user
    When el usuario ingresa el username "problem_user"
    And el usuario ingresa la contraseña "secret_sauce"
    And el usuario inicia la sesión en el botón de login
    Then el usuario está en la página de inventario
    And todas las imágenes de productos son idénticas
    
    # Agregar solo un producto que funciona
    When el usuario agrega el producto número 1 al carrito
    Then el contador del carrito muestra 1 items
    
    # Proceder directamente al checkout
    When el usuario procede al checkout
    Then el usuario está en la página de información del checkout
    
    # Usar workaround para completar formulario
    When el usuario completa el formulario con nombre "Simple", apellido "Test" y código postal "12345"
    And el usuario hace click en Continue
    Then el usuario está en la página de resumen del checkout
    And el resumen muestra 1 productos
    
    # Finalizar
    When el usuario hace click en Finish
    Then el usuario está en la página de confirmación
    And el usuario ve el mensaje "Thank you for your order!"