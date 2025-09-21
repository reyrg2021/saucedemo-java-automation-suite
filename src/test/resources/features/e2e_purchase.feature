@e2e @purchase
Feature: Flujo completo de compra E2E
    Como usuario del sistema
    Quiero poder completar una compra de principio a fin
    Para validar todo el proceso de compra

    Background:
        Given que el usuario está en la página de login de Saucedemo

    @standard-user @happy-path @smoke @not-requiere-login
    Scenario: Compra exitosa con standard_user - Happy Path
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
        
        When el usuario completa el formulario con nombre "John", apellido "Doe" y código postal "12345"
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

    @problem-user @bug @checkout-bug @not-requiere-login
    Scenario: Intento de compra con problem_user - Bugs esperados
        When el usuario ingresa el username "problem_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inventario
        And todas las imágenes de productos son idénticas
        
        # Solo puede agregar productos específicos
        When el usuario intenta agregar el producto en posición 1 al carrito
        And el usuario intenta agregar el producto en posición 2 al carrito
        And el usuario intenta agregar el producto en posición 3 al carrito
        And el usuario intenta agregar el producto en posición 4 al carrito
        And el usuario intenta agregar el producto en posición 5 al carrito
        And el usuario intenta agregar el producto en posición 6 al carrito
        Then solo los productos en posiciones 1, 2 y 5 están en el carrito
        
        When el usuario hace click en el carrito
        Then el usuario está en la página del carrito
        And el usuario puede remover productos desde el carrito
        
        When el usuario hace click en Checkout
        Then el usuario está en la página de información del checkout
        
        # Bug del campo Last Name
        When el usuario intenta llenar el formulario con problem_user
        Then el campo Last Name redirige al campo First Name
        And el usuario debe usar un workaround para completar el formulario

    @performance-glitch-user @performance @not-requiere-login
    Scenario: Compra con performance_glitch_user - Medición de performance
        When el usuario ingresa el username "performance_glitch_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión con medición de tiempo
        Then el tiempo de login excede 2 segundos
        
        When el usuario agrega productos al carrito con medición de tiempo
        Then cada acción toma más de 1 segundo
        
        When el usuario navega al carrito con medición de tiempo
        And el usuario procede al checkout con medición de tiempo
        Then cada navegación es notablemente lenta

    @error-user @bug @sorting-error @not-requiere-login
    Scenario: Compra con error_user - Errores en ordenamiento y checkout
        When el usuario ingresa el username "error_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inventario
        
        When el usuario intenta ordenar los productos
        Then ocurre un error en el ordenamiento
        
        When el usuario agrega un producto al carrito
        And el usuario procede al checkout
        Then el campo Last Name tiene el mismo bug que problem_user

    @visual-user @visual-bug @not-requiere-login
    Scenario: Compra con visual_user - Problemas visuales
        When el usuario ingresa el username "visual_user"
        And el usuario ingresa la contraseña "secret_sauce"
        And el usuario inicia la sesión en el botón de login
        Then el usuario está en la página de inventario
        And hay problemas visuales evidentes
        And el ordenamiento no funciona correctamente
        
        When el usuario completa una compra a pesar de los problemas visuales
        Then la funcionalidad básica sigue operativa

    @cart-management @requiere-login
    Scenario: Gestión del carrito - Agregar, remover y actualizar
        # Auto-login se ejecuta automáticamente por el hook
        Then el usuario está en la página de inventario
        
        # Agregar múltiples productos
        When el usuario agrega todos los productos disponibles al carrito
        Then el contador del carrito muestra 6 items
        
        # Remover desde el inventario
        When el usuario remueve 3 productos desde la página de inventario
        Then el contador del carrito muestra 3 items
        
        # Navegar al carrito
        When el usuario hace click en el carrito
        Then el carrito contiene 3 productos
        
        # Remover desde el carrito
        When el usuario remueve todos los productos del carrito
        Then el carrito está vacío
        And aparece el mensaje de carrito vacío
        
        # Continuar comprando
        When el usuario hace click en Continue Shopping
        Then el usuario está en la página de inventario

    @checkout-validations @requiere-login
    Scenario: Validaciones del formulario de checkout
        When el usuario agrega un producto al carrito
        And el usuario procede al checkout
        Then el usuario está en la página de información del checkout
        
        # Validación de campos requeridos
        When el usuario hace click en Continue sin llenar el formulario
        Then aparece un error indicando que First Name es requerido
        
        When el usuario ingresa solo el nombre "John"
        And el usuario hace click en Continue
        Then aparece un error indicando que Last Name es requerido
        
        When el usuario ingresa el apellido "Doe"
        And el usuario hace click en Continue
        Then aparece un error indicando que Postal Code es requerido
        
        # Cancelar checkout
        When el usuario hace click en Cancel
        Then el usuario regresa al carrito

    @multiple-products-calculation @requiere-login
    Scenario: Verificación de cálculos con múltiples productos
        When el usuario agrega el producto más caro al carrito
        And el usuario agrega el producto más barato al carrito
        And el usuario agrega un producto de precio medio al carrito
        Then el contador del carrito muestra 3 items
        
        When el usuario procede hasta el resumen del checkout
        Then el subtotal es la suma correcta de los 3 productos
        And el tax es aproximadamente 8% del subtotal
        And el total es exactamente subtotal + tax

    @logout-flow @requiere-login
    Scenario: Logout después de agregar productos
        When el usuario agrega 2 productos al carrito
        And el usuario abre el menú lateral
        And el usuario hace click en Logout
        Then el usuario está en la página de login
        
        When el usuario inicia sesión nuevamente
        Then el carrito está vacío