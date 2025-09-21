package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {
    
    // ========== LOCALIZADORES ==========
    // Contenedores principales
    private final By cartContainer = By.className("cart_contents_container");
    private final By cartList = By.className("cart_list");
    private final By cartItem = By.className("cart_item");
    
    // Información del producto en carrito
    private final By cartItemName = By.className("inventory_item_name");
    private final By cartItemDesc = By.className("inventory_item_desc");
    private final By cartItemPrice = By.className("inventory_item_price");
    private final By cartQuantity = By.className("cart_quantity");
    
    // Botones
    private final By removeButton = By.xpath("//button[text()='Remove']");
    private final By continueShoppingButton = By.cssSelector("[data-test='continue-shopping']");
    private final By checkoutButton = By.cssSelector("[data-test='checkout']");
    
    // Título y etiquetas
    private final By pageTitle = By.className("title");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartQuantityLabel = By.className("cart_quantity_label");
    private final By cartDescLabel = By.className("cart_desc_label");
    
    // Constructor
    public CartPage(WebDriver driver) {
        super(driver);
    }
    
    // ========== MÉTODOS DE VERIFICACIÓN ==========
    
    public boolean isCartPageDisplayed() {
        return isElementVisible(cartContainer) && 
               getCurrentUrl().contains("/cart");
    }
    
    public String getPageTitleText() {
        return getText(pageTitle);
    }
    
    public boolean isCartEmpty() {
        List<WebElement> items = findElements(cartItem);
        // El carrito vacío aún muestra los headers pero no items
        return items.isEmpty() || items.size() == 0;
    }
    
    public int getCartItemCount() {
        List<WebElement> items = findElements(cartItem);
        log("Número de items en el carrito: " + items.size());
        return items.size();
    }
    
    // ========== INFORMACIÓN DE PRODUCTOS ==========
    
    public List<String> getAllProductNamesInCart() {
        return findElements(cartItemName).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public List<String> getAllProductPricesInCart() {
        return findElements(cartItemPrice).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public List<String> getAllProductQuantities() {
        return findElements(cartQuantity).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public WebElement getCartItemByIndex(int index) {
        List<WebElement> items = findElements(cartItem);
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        }
        return null;
    }
    
    public WebElement getCartItemByName(String productName) {
        List<WebElement> items = findElements(cartItem);
        for (WebElement item : items) {
            String name = item.findElement(cartItemName).getText();
            if (name.equals(productName)) {
                return item;
            }
        }
        return null;
    }
    
    public boolean isProductInCart(String productName) {
        WebElement item = getCartItemByName(productName);
        return item != null;
    }
    
    public String getProductQuantity(String productName) {
        WebElement item = getCartItemByName(productName);
        if (item != null) {
            return item.findElement(cartQuantity).getText();
        }
        return "0";
    }
    
    public String getProductPrice(String productName) {
        WebElement item = getCartItemByName(productName);
        if (item != null) {
            return item.findElement(cartItemPrice).getText();
        }
        return "";
    }
    
    // ========== ACCIONES DE CARRITO ==========
    
    public void removeProductFromCart(int index) {
        WebElement item = getCartItemByIndex(index);
        if (item != null) {
            WebElement removeBtn = item.findElement(removeButton);
            removeBtn.click();
            log("Producto removido del carrito en índice: " + index);
        }
    }
    
    public void removeProductFromCartByName(String productName) {
        WebElement item = getCartItemByName(productName);
        if (item != null) {
            WebElement removeBtn = item.findElement(removeButton);
            removeBtn.click();
            log("Producto '" + productName + "' removido del carrito");
        }
    }
    
    public void removeAllProductsFromCart() {
        List<WebElement> removeButtons = findElements(removeButton);
        int count = removeButtons.size();
        
        // Remover de atrás hacia adelante para evitar problemas de índice
        for (int i = count - 1; i >= 0; i--) {
            removeButtons.get(i).click();
            waitForSeconds(1); // Pequeña espera entre remociones
        }
        log("Todos los productos removidos del carrito");
    }
    
    // ========== NAVEGACIÓN ==========
    
    public void clickContinueShopping() {
        click(continueShoppingButton);
        log("Click en Continue Shopping");
    }
    
    public void clickCheckout() {
        click(checkoutButton);
        log("Click en Checkout");
    }
    
    public void proceedToCheckout() {
        if (!isCartEmpty()) {
            clickCheckout();
        } else {
            log("No se puede proceder al checkout - carrito vacío");
        }
    }
    
    // ========== VALIDACIONES ==========
    
    public boolean validateCartItem(String productName, String expectedPrice, String expectedQuantity) {
        WebElement item = getCartItemByName(productName);
        if (item == null) {
            log("Producto no encontrado en carrito: " + productName);
            return false;
        }
        
        String actualPrice = item.findElement(cartItemPrice).getText();
        String actualQuantity = item.findElement(cartQuantity).getText();
        
        boolean priceMatch = actualPrice.equals(expectedPrice);
        boolean quantityMatch = actualQuantity.equals(expectedQuantity);
        
        log("Validación de " + productName + ":");
        log("  Precio - Esperado: " + expectedPrice + ", Actual: " + actualPrice);
        log("  Cantidad - Esperado: " + expectedQuantity + ", Actual: " + actualQuantity);
        
        return priceMatch && quantityMatch;
    }
    
    public double calculateTotalPrice() {
        List<String> prices = getAllProductPricesInCart();
        List<String> quantities = getAllProductQuantities();
        
        double total = 0.0;
        for (int i = 0; i < prices.size(); i++) {
            double price = Double.parseDouble(prices.get(i).replace("$", ""));
            int quantity = Integer.parseInt(quantities.get(i));
            total += price * quantity;
        }
        
        log("Total calculado del carrito: $" + String.format("%.2f", total));
        return total;
    }
    
    // ========== VERIFICACIÓN DE BUGS ==========
    
    // Para problem_user - verificar si Remove funciona desde el carrito
    public boolean canRemoveProductsFromCart() {
        if (isCartEmpty()) {
            log("Carrito vacío - no hay productos para remover");
            return false;
        }
        
        int initialCount = getCartItemCount();
        removeProductFromCart(0);
        waitForSeconds(1);
        int finalCount = getCartItemCount();
        
        boolean canRemove = finalCount < initialCount;
        log("¿Se pueden remover productos del carrito? " + canRemove);
        
        return canRemove;
    }
    
    public boolean isCheckoutButtonEnabled() {
        WebElement button = waitForElement(checkoutButton);
        return button.isEnabled();
    }
    
    public boolean isContinueShoppingButtonEnabled() {
        WebElement button = waitForElement(continueShoppingButton);
        return button.isEnabled();
    }
    
    // ========== MÉTODOS DE DEBUG ==========
    
    public void printCartContents() {
        System.out.println("=== CONTENIDO DEL CARRITO ===");
        List<String> names = getAllProductNamesInCart();
        List<String> prices = getAllProductPricesInCart();
        List<String> quantities = getAllProductQuantities();
        
        for (int i = 0; i < names.size(); i++) {
            System.out.println("Producto " + (i + 1) + ":");
            System.out.println("  Nombre: " + names.get(i));
            System.out.println("  Precio: " + prices.get(i));
            System.out.println("  Cantidad: " + quantities.get(i));
        }
        System.out.println("Total items: " + names.size());
        System.out.println("Total precio: $" + String.format("%.2f", calculateTotalPrice()));
        System.out.println("============================");
    }
}