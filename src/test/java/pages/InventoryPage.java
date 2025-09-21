package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.NoSuchElementException;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {
    
    // ========== LOCALIZADORES ==========
    // Contenedores principales
    private final By inventoryContainer = By.className("inventory_container");
    private final By inventoryList = By.className("inventory_list");
    private final By inventoryItem = By.className("inventory_item");
    
    // Información del producto
    private final By productName = By.className("inventory_item_name");
    private final By productDescription = By.className("inventory_item_desc");
    private final By productPrice = By.className("inventory_item_price");
    private final By productImage = By.cssSelector(".inventory_item_img img");
    
    // Botones - Corregidos basándose en tus selectores HTML
    private final By addToCartButton = By.xpath("//button[starts-with(@data-test,'add-to-cart')]");
    private final By removeButton = By.xpath("//button[starts-with(@data-test,'remove')]");
    
    // Ordenamiento
    private final By sortDropdown = By.className("product_sort_container");
    
    // Carrito - Basado en tus selectores HTML
    private final By shoppingCartBadge = By.className("shopping_cart_badge");
    private final By shoppingCartLink = By.className("shopping_cart_link");
    
    // Menú lateral
    private final By burgerMenuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By allItemsLink = By.id("inventory_sidebar_link");
    private final By aboutLink = By.id("about_sidebar_link");
    private final By resetAppLink = By.id("reset_sidebar_link");
    
    // Título de la página
    private final By pageTitle = By.className("title");
    
    // Constructor
    public InventoryPage(WebDriver driver) {
        super(driver);
    }
    
    // ========== MÉTODOS DE VERIFICACIÓN MEJORADOS ==========
    
    public boolean isInventoryPageDisplayed() {
        try {
            boolean containerVisible = isElementVisible(inventoryContainer);
            boolean urlCorrect = getCurrentUrl().contains("/inventory");
            
            log("Verificación página inventario:");
            log("  Container visible: " + containerVisible);
            log("  URL correcta: " + urlCorrect);
            log("  URL actual: " + getCurrentUrl());
            
            return containerVisible && urlCorrect;
        } catch (Exception e) {
            log("Error verificando página de inventario: " + e.getMessage());
            return false;
        }
    }
    
    public String getPageTitleText() {
        try {
            return getText(pageTitle);
        } catch (Exception e) {
            log("Error obteniendo título de página: " + e.getMessage());
            return "";
        }
    }
    
    public int getProductCount() {
        return findElements(inventoryItem).size();
    }
    
    public boolean verifyProductCount(int expectedCount) {
        int actualCount = getProductCount();
        log("Productos esperados: " + expectedCount + ", Productos encontrados: " + actualCount);
        return actualCount == expectedCount;
    }
    
    // ========== MÉTODOS DE PRODUCTOS ==========
    
    public List<String> getAllProductNames() {
        return findElements(productName).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public List<String> getAllProductPrices() {
        return findElements(productPrice).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public List<String> getAllProductDescriptions() {
        return findElements(productDescription).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public List<String> getAllProductImageSrcs() {
        return findElements(productImage).stream()
                .map(element -> element.getAttribute("src"))
                .collect(Collectors.toList());
    }
    
    // Verificar si todas las imágenes son iguales (para problem_user)
    public boolean areAllImagesIdentical() {
        List<String> images = getAllProductImageSrcs();
        if (images.isEmpty()) return false;
        String firstImage = images.get(0);
        return images.stream().allMatch(img -> img.equals(firstImage));
    }
    
    // Obtener producto por índice (0-based)
    public WebElement getProductByIndex(int index) {
        List<WebElement> products = findElements(inventoryItem);
        if (index >= 0 && index < products.size()) {
            return products.get(index);
        }
        return null;
    }
    
    // Obtener producto por nombre
    public WebElement getProductByName(String name) {
        List<WebElement> products = findElements(inventoryItem);
        for (WebElement product : products) {
            String productName = product.findElement(this.productName).getText();
            if (productName.equals(name)) {
                return product;
            }
        }
        return null;
    }
    
    // ========== MÉTODOS DE CARRITO MEJORADOS ==========
    
    public void addProductToCart(int productIndex) {
        try {
            WebElement product = getProductByIndex(productIndex);
            if (product != null) {
                // Obtener nombre del producto para logging
                String productName = product.findElement(By.className("inventory_item_name")).getText();
                log("Intentando agregar producto: " + productName);
                
                // Buscar el botón específico dentro del producto
                WebElement addButton = null;
                
                // Método 1: Buscar botón específico por data-test
                try {
                    addButton = product.findElement(By.cssSelector("[data-test^='add-to-cart']"));
                    log("✅ Botón encontrado usando data-test específico");
                } catch (NoSuchElementException e) {
                    // Método 2: Buscar cualquier botón Add to cart en este producto
                    try {
                        addButton = product.findElement(By.xpath(".//button[text()='Add to cart']"));
                        log("✅ Botón encontrado usando texto");
                    } catch (NoSuchElementException e2) {
                        log("❌ ERROR: No se encontró botón Add to cart");
                        debugProductButtons(productIndex);
                        return;
                    }
                }
                
                if (addButton != null && addButton.isDisplayed() && addButton.isEnabled()) {
                    // Hacer scroll para asegurar visibilidad
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("arguments[0].scrollIntoView(true);", addButton);
                    Thread.sleep(500);
                    
                    // Hacer click usando JavaScript para evitar problemas de intercepción
                    js.executeScript("arguments[0].click();", addButton);
                    log("✅ Click realizado usando JavaScript");
                    
                    // Esperar más tiempo para el procesamiento
                    Thread.sleep(2000);
                    
                    // Verificar cambio a Remove usando selector más específico
                    boolean buttonChanged = false;
                    try {
                        // Buscar botón Remove en el mismo producto
                        WebElement removeButton = product.findElement(By.cssSelector("[data-test^='remove']"));
                        if (removeButton.isDisplayed()) {
                            buttonChanged = true;
                            log("✅ Botón cambió correctamente a Remove");
                        }
                    } catch (NoSuchElementException e) {
                        // Intentar buscar por texto
                        try {
                            WebElement removeButton = product.findElement(By.xpath(".//button[text()='Remove']"));
                            if (removeButton.isDisplayed()) {
                                buttonChanged = true;
                                log("✅ Botón Remove encontrado por texto");
                            }
                        } catch (NoSuchElementException e2) {
                            log("⚠️ Botón no cambió a Remove");
                        }
                    }
                    
                    // Verificar contador del carrito con múltiples selectores
                    int cartCount = getCartItemCountImproved();
                    log("Contador del carrito después del click: " + cartCount);
                    
                    if (buttonChanged || cartCount > 0) {
                        log("✅ Producto agregado exitosamente al carrito");
                    } else {
                        log("❌ El producto no se agregó correctamente");
                        debugCartState();
                    }
                } else {
                    log("❌ ERROR: Botón Add to cart no está disponible");
                }
            } else {
                log("❌ ERROR: No se pudo encontrar el producto en índice " + productIndex);
            }
        } catch (Exception e) {
            log("❌ ERROR CRÍTICO: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void addProductToCartByName(String productName) {
        try {
            WebElement product = getProductByName(productName);
            if (product != null) {
                log("Intentando agregar producto por nombre: " + productName);
                
                WebElement addButton = null;
                
                // Método 1: Buscar por data-test (más confiable)
                try {
                    addButton = product.findElement(By.cssSelector("[data-test^='add-to-cart']"));
                    log("✅ Botón encontrado usando data-test");
                } catch (NoSuchElementException e) {
                    // Método 2: Buscar por texto
                    try {
                        addButton = product.findElement(By.xpath(".//button[text()='Add to cart']"));
                        log("✅ Botón encontrado usando texto");
                    } catch (NoSuchElementException e2) {
                        log("❌ ERROR: No se encontró botón Add to cart para " + productName);
                        return;
                    }
                }
                
                if (addButton != null && addButton.isDisplayed() && addButton.isEnabled()) {
                    // Usar JavaScript para el click
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("arguments[0].scrollIntoView(true);", addButton);
                    Thread.sleep(500);
                    js.executeScript("arguments[0].click();", addButton);
                    
                    Thread.sleep(2000);
                    
                    // Verificar que se agregó
                    try {
                        WebElement removeButton = product.findElement(By.cssSelector("[data-test^='remove']"));
                        if (removeButton.isDisplayed()) {
                            log("✅ Producto '" + productName + "' agregado exitosamente al carrito");
                        }
                    } catch (NoSuchElementException e) {
                        log("⚠️ ADVERTENCIA: El botón no cambió a Remove para producto '" + productName + "'");
                    }
                } else {
                    log("❌ ERROR: Botón Add to cart no está disponible para producto '" + productName + "'");
                }
            } else {
                log("❌ ERROR: No se pudo encontrar el producto '" + productName + "'");
            }
        } catch (Exception e) {
            log("❌ ERROR al agregar producto '" + productName + "': " + e.getMessage());
        }
    }
    
    public void removeProductFromCart(int productIndex) {
        try {
            WebElement product = getProductByIndex(productIndex);
            if (product != null) {
                WebElement removeBtn = null;
                
                // Buscar botón Remove por data-test primero
                try {
                    removeBtn = product.findElement(By.cssSelector("[data-test^='remove']"));
                } catch (NoSuchElementException e) {
                    // Fallback a texto
                    removeBtn = product.findElement(By.xpath(".//button[text()='Remove']"));
                }
                
                if (removeBtn != null) {
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("arguments[0].click();", removeBtn);
                    Thread.sleep(1000);
                    log("Producto " + productIndex + " removido del carrito");
                }
            }
        } catch (Exception e) {
            log("ERROR al remover producto " + productIndex + ": " + e.getMessage());
        }
    }
    
    public boolean isProductInCart(int productIndex) {
        WebElement product = getProductByIndex(productIndex);
        if (product != null) {
            // Buscar botón Remove por data-test primero
            try {
                WebElement removeButton = product.findElement(By.cssSelector("[data-test^='remove']"));
                return removeButton.isDisplayed();
            } catch (NoSuchElementException e) {
                // Fallback a texto
                try {
                    WebElement removeButton = product.findElement(By.xpath(".//button[text()='Remove']"));
                    return removeButton.isDisplayed();
                } catch (NoSuchElementException e2) {
                    return false;
                }
            }
        }
        return false;
    }
    
    // Verificar cuáles productos pueden ser agregados (para problem_user)
    public List<Integer> getAddableProductIndices() {
        List<Integer> addableIndices = new java.util.ArrayList<>();
        List<WebElement> products = findElements(inventoryItem);
        
        for (int i = 0; i < products.size(); i++) {
            WebElement product = products.get(i);
            // Buscar botones Add to cart por data-test
            List<WebElement> addButtons = product.findElements(By.cssSelector("[data-test^='add-to-cart']"));
            if (addButtons.isEmpty()) {
                // Fallback a texto
                addButtons = product.findElements(By.xpath(".//button[text()='Add to cart']"));
            }
            
            if (!addButtons.isEmpty() && addButtons.get(0).isEnabled()) {
                addableIndices.add(i);
            }
        }
        return addableIndices;
    }
    
    // Método original mantenido para compatibilidad
    public int getCartItemCount() {
        return getCartItemCountImproved();
    }
    
    // Método mejorado para obtener contador del carrito
    public int getCartItemCountImproved() {
        try {
            // Método 1: Por clase
            WebElement badge = driver.findElement(By.className("shopping_cart_badge"));
            if (badge.isDisplayed()) {
                String text = badge.getText();
                log("Badge encontrado por clase: '" + text + "'");
                return Integer.parseInt(text);
            }
        } catch (Exception e1) {
            try {
                // Método 2: Por data-test
                WebElement badge = driver.findElement(By.cssSelector("[data-test='shopping-cart-badge']"));
                if (badge.isDisplayed()) {
                    String text = badge.getText();
                    log("Badge encontrado por data-test: '" + text + "'");
                    return Integer.parseInt(text);
                }
            } catch (Exception e2) {
                log("Badge del carrito no visible o no encontrado");
            }
        }
        return 0;
    }
    
    public void clickShoppingCart() {
        try {
            // Intentar click por clase primero
            WebElement cartLink = driver.findElement(By.className("shopping_cart_link"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", cartLink);
            log("Click en el carrito de compras");
        } catch (Exception e) {
            try {
                // Fallback por data-test
                WebElement cartLink = driver.findElement(By.cssSelector("[data-test='shopping-cart-link']"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", cartLink);
                log("Click en el carrito de compras (data-test)");
            } catch (Exception e2) {
                log("ERROR: No se pudo hacer click en el carrito: " + e2.getMessage());
            }
        }
    }
    
    // ========== MÉTODOS DE ORDENAMIENTO MEJORADOS ==========
    
    public void selectSortOption(String optionText) {
        try {
            // Verificar que estamos en la página correcta antes de ordenar
            if (!isInventoryPageDisplayed()) {
                log("ERROR: No estamos en la página de inventario, no se puede ordenar");
                return;
            }
            
            // Esperar a que el dropdown esté disponible
            waitForElementVisible(sortDropdown);
            
            Select dropdown = new Select(driver.findElement(sortDropdown));
            dropdown.selectByVisibleText(optionText);
            log("Opción de ordenamiento seleccionada: " + optionText);
            waitForSeconds(2); // Esperar más tiempo para que se aplique el ordenamiento
        } catch (Exception e) {
            log("ERROR al seleccionar opción de ordenamiento '" + optionText + "': " + e.getMessage());
            throw new RuntimeException("No se pudo aplicar ordenamiento: " + e.getMessage());
        }
    }
    
    public void sortByNameAZ() {
        selectSortOption("Name (A to Z)");
    }
    
    public void sortByNameZA() {
        selectSortOption("Name (Z to A)");
    }
    
    public void sortByPriceLowHigh() {
        selectSortOption("Price (low to high)");
    }
    
    public void sortByPriceHighLow() {
        selectSortOption("Price (high to low)");
    }
    
    public String getCurrentSortOption() {
        try {
            Select dropdown = new Select(driver.findElement(sortDropdown));
            return dropdown.getFirstSelectedOption().getText();
        } catch (Exception e) {
            log("Error obteniendo opción de ordenamiento actual: " + e.getMessage());
            return "";
        }
    }
    
    // Verificar si el ordenamiento funciona correctamente
    public boolean isProductListSortedByNameAZ() {
        List<String> names = getAllProductNames();
        List<String> sortedNames = new java.util.ArrayList<>(names);
        java.util.Collections.sort(sortedNames);
        boolean isOrdered = names.equals(sortedNames);
        log("Verificación ordenamiento A-Z: " + isOrdered);
        return isOrdered;
    }
    
    public boolean isProductListSortedByNameZA() {
        List<String> names = getAllProductNames();
        List<String> sortedNames = new java.util.ArrayList<>(names);
        java.util.Collections.sort(sortedNames, java.util.Collections.reverseOrder());
        boolean isOrdered = names.equals(sortedNames);
        log("Verificación ordenamiento Z-A: " + isOrdered);
        return isOrdered;
    }
    
    public boolean isProductListSortedByPriceLowHigh() {
        List<String> prices = getAllProductPrices();
        List<Double> numericPrices = prices.stream()
                .map(p -> Double.parseDouble(p.replace("$", "")))
                .collect(Collectors.toList());
        
        List<Double> sortedPrices = new java.util.ArrayList<>(numericPrices);
        java.util.Collections.sort(sortedPrices);
        
        boolean isOrdered = numericPrices.equals(sortedPrices);
        log("Verificación ordenamiento precio bajo-alto: " + isOrdered);
        return isOrdered;
    }
    
    public boolean isProductListSortedByPriceHighLow() {
        List<String> prices = getAllProductPrices();
        List<Double> numericPrices = prices.stream()
                .map(p -> Double.parseDouble(p.replace("$", "")))
                .collect(Collectors.toList());
        
        List<Double> sortedPrices = new java.util.ArrayList<>(numericPrices);
        java.util.Collections.sort(sortedPrices, java.util.Collections.reverseOrder());
        
        boolean isOrdered = numericPrices.equals(sortedPrices);
        log("Verificación ordenamiento precio alto-bajo: " + isOrdered);
        return isOrdered;
    }
    
    // ========== MÉTODOS DEL MENÚ LATERAL ==========
    
    public void openBurgerMenu() {
        try {
            WebElement menuButton = waitForElementClickable(burgerMenuButton);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", menuButton);
            Thread.sleep(1000); // Esperar animación del menú
            log("Menú lateral abierto");
        } catch (Exception e) {
            log("ERROR abriendo menú lateral: " + e.getMessage());
        }
    }
    
    public void logout() {
        openBurgerMenu();
        try {
            WebElement logoutElement = waitForElementClickable(logoutLink);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", logoutElement);
            log("Logout ejecutado");
        } catch (Exception e) {
            log("ERROR en logout: " + e.getMessage());
        }
    }
    
    public void clickAllItems() {
        openBurgerMenu();
        click(allItemsLink);
        log("Click en All Items");
    }
    
    public void resetAppState() {
        openBurgerMenu();
        click(resetAppLink);
        log("Reset App State ejecutado");
    }
    
    public void clickAbout() {
        openBurgerMenu();
        click(aboutLink);
        log("Click en About");
    }
    
    // ========== MÉTODOS DE NAVEGACIÓN ==========
    
    public void clickOnProduct(int productIndex) {
        WebElement product = getProductByIndex(productIndex);
        if (product != null) {
            WebElement nameElement = product.findElement(productName);
            nameElement.click();
            log("Click en producto índice: " + productIndex);
        }
    }
    
    public void clickOnProductByName(String name) {
        WebElement product = getProductByName(name);
        if (product != null) {
            WebElement nameElement = product.findElement(productName);
            nameElement.click();
            log("Click en producto: " + name);
        }
    }
    
    // ========== MÉTODOS DE VALIDACIÓN ==========
    
    public boolean validateProductInfo(int index, String expectedName, String expectedPrice) {
        WebElement product = getProductByIndex(index);
        if (product != null) {
            String actualName = product.findElement(productName).getText();
            String actualPrice = product.findElement(productPrice).getText();
            
            boolean nameMatch = actualName.equals(expectedName);
            boolean priceMatch = actualPrice.equals(expectedPrice);
            
            log("Validación producto " + index + ":");
            log("  Nombre - Esperado: " + expectedName + ", Actual: " + actualName);
            log("  Precio - Esperado: " + expectedPrice + ", Actual: " + actualPrice);
            
            return nameMatch && priceMatch;
        }
        return false;
    }
    
    // ========== MÉTODOS DE DEBUG ==========
    
    public void debugProductButtons(int productIndex) {
        try {
            WebElement product = getProductByIndex(productIndex);
            if (product != null) {
                System.out.println("=== DEBUG PRODUCTO " + productIndex + " ===");
                
                // Información general del producto
                try {
                    String productName = product.findElement(By.className("inventory_item_name")).getText();
                    String productPrice = product.findElement(By.className("inventory_item_price")).getText();
                    System.out.println("Producto: " + productName + " - " + productPrice);
                } catch (Exception e) {
                    System.out.println("No se pudo obtener nombre/precio del producto");
                }
                
                // Buscar TODOS los botones en el producto
                List<WebElement> allButtons = product.findElements(By.tagName("button"));
                System.out.println("Botones encontrados: " + allButtons.size());
                
                for (int i = 0; i < allButtons.size(); i++) {
                    WebElement btn = allButtons.get(i);
                    System.out.println("Botón " + i + ":");
                    System.out.println("  Texto: '" + btn.getText() + "'");
                    System.out.println("  data-test: '" + btn.getAttribute("data-test") + "'");
                    System.out.println("  id: '" + btn.getAttribute("id") + "'");
                    System.out.println("  class: '" + btn.getAttribute("class") + "'");
                    System.out.println("  Visible: " + btn.isDisplayed());
                    System.out.println("  Habilitado: " + btn.isEnabled());
                }
                
                System.out.println("=============================");
            }
        } catch (Exception e) {
            System.out.println("Error en debug: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Método para debug del estado del carrito
    public void debugCartState() {
        System.out.println("=== DEBUG ESTADO DEL CARRITO ===");
        try {
            // Buscar todos los elementos relacionados con el carrito
            List<WebElement> cartElements = driver.findElements(By.xpath("//*[contains(@class,'cart') or contains(@data-test,'cart')]"));
            System.out.println("Elementos de carrito encontrados: " + cartElements.size());
            
            for (WebElement element : cartElements) {
                System.out.println("Elemento: " + element.getTagName());
                System.out.println("  Texto: '" + element.getText() + "'");
                System.out.println("  Clase: " + element.getAttribute("class"));
                System.out.println("  Data-test: " + element.getAttribute("data-test"));
                System.out.println("  Visible: " + element.isDisplayed());
            }
        } catch (Exception e) {
            System.out.println("Error en debug: " + e.getMessage());
        }
        System.out.println("===============================");
    }
    
    public void debugPageState() {
        System.out.println("=== DEBUG ESTADO DE PÁGINA ===");
        System.out.println("URL actual: " + getCurrentUrl());
        System.out.println("Página de inventario visible: " + isInventoryPageDisplayed());
        System.out.println("Número de productos: " + getProductCount());
        System.out.println("Contador del carrito: " + getCartItemCountImproved());
        System.out.println("Badge del carrito visible: " + isElementVisible(shoppingCartBadge));
        System.out.println("=============================");
    }
    
    // ========== MÉTODOS DE UTILIDAD ==========
    
    // Método para esperar que la página esté completamente cargada
    public void waitForPageToLoad() {
        try {
            waitForElementVisible(inventoryContainer);
            waitForElementVisible(pageTitle);
            waitForSeconds(1); // Espera adicional para asegurar carga completa
            log("Página de inventario cargada completamente");
        } catch (Exception e) {
            log("Error esperando carga de página: " + e.getMessage());
        }
    }
    
    // Método para debug - imprimir estado actual de la página
    public void printPageState() {
        System.out.println("=== ESTADO DE LA PÁGINA DE INVENTARIO ===");
        System.out.println("URL actual: " + getCurrentUrl());
        System.out.println("Página de inventario visible: " + isInventoryPageDisplayed());
        System.out.println("Número de productos: " + getProductCount());
        System.out.println("Contador del carrito: " + getCartItemCountImproved());
        System.out.println("Título de página: " + getPageTitleText());
        System.out.println("========================================");
    }
}