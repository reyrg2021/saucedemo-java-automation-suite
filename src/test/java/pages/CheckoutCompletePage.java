package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {
    
    // ========== LOCALIZADORES ==========
    // Contenedor principal
    private final By checkoutCompleteContainer = By.id("checkout_complete_container");
    
    // Elementos de confirmación
    private final By completeHeader = By.className("complete-header");
    private final By completeText = By.className("complete-text");
    private final By ponyExpressImage = By.className("pony_express");
    
    // Botón
    private final By backHomeButton = By.cssSelector("[data-test='back-to-products']");
    
    // Título
    private final By pageTitle = By.className("title");
    
    // Mensajes esperados
    private static final String EXPECTED_HEADER = "Thank you for your order!";
    private static final String EXPECTED_TEXT = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";
    private static final String EXPECTED_TITLE = "Checkout: Complete!";
    
    // Constructor
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }
    
    // ========== MÉTODOS DE VERIFICACIÓN ==========
    
    public boolean isCheckoutCompleteDisplayed() {
        return isElementVisible(checkoutCompleteContainer) && 
               getCurrentUrl().contains("/checkout-complete");
    }
    
    public String getPageTitleText() {
        return getText(pageTitle);
    }
    
    public boolean isOrderCompleteMessageDisplayed() {
        return isElementVisible(completeHeader) && isElementVisible(completeText);
    }
    
    public String getCompleteHeaderText() {
        return getText(completeHeader);
    }
    
    public String getCompleteMessageText() {
        return getText(completeText);
    }
    
    public boolean isPonyImageDisplayed() {
        return isElementVisible(ponyExpressImage);
    }
    
    // ========== VALIDACIONES ==========
    
    public boolean validateSuccessPage() {
        boolean urlCorrect = getCurrentUrl().contains("/checkout-complete");
        boolean containerVisible = isElementVisible(checkoutCompleteContainer);
        boolean headerVisible = isElementVisible(completeHeader);
        boolean messageVisible = isElementVisible(completeText);
        boolean buttonVisible = isElementVisible(backHomeButton);
        boolean imageVisible = isPonyImageDisplayed();
        
        log("Validación de página de éxito:");
        log("  URL correcta: " + urlCorrect);
        log("  Contenedor visible: " + containerVisible);
        log("  Header visible: " + headerVisible);
        log("  Mensaje visible: " + messageVisible);
        log("  Botón Back Home visible: " + buttonVisible);
        log("  Imagen Pony visible: " + imageVisible);
        
        return urlCorrect && containerVisible && headerVisible && 
               messageVisible && buttonVisible && imageVisible;
    }
    
    public boolean validateCompleteHeader() {
        String actualHeader = getCompleteHeaderText();
        boolean matches = EXPECTED_HEADER.equals(actualHeader);
        
        log("Validación de header de confirmación:");
        log("  Esperado: " + EXPECTED_HEADER);
        log("  Actual: " + actualHeader);
        log("  ¿Coincide? " + matches);
        
        return matches;
    }
    
    public boolean validateCompleteMessage() {
        String actualMessage = getCompleteMessageText();
        boolean matches = EXPECTED_TEXT.equals(actualMessage);
        
        log("Validación de mensaje de confirmación:");
        log("  Esperado: " + EXPECTED_TEXT);
        log("  Actual: " + actualMessage);
        log("  ¿Coincide? " + matches);
        
        return matches;
    }
    
    public boolean validatePageTitle() {
        String actualTitle = getPageTitleText();
        boolean matches = EXPECTED_TITLE.equals(actualTitle);
        
        log("Validación de título de página:");
        log("  Esperado: " + EXPECTED_TITLE);
        log("  Actual: " + actualTitle);
        log("  ¿Coincide? " + matches);
        
        return matches;
    }
    
    public boolean validateCompletePageContent() {
        return validateCompleteHeader() && 
               validateCompleteMessage() && 
               validatePageTitle();
    }
    
    // ========== NAVEGACIÓN ==========
    
    public void clickBackHome() {
        click(backHomeButton);
        log("Click en Back Home");
    }
    
    public boolean isBackHomeButtonEnabled() {
        return isElementEnabled(backHomeButton);
    }
    
    public void returnToProducts() {
        if (isBackHomeButtonEnabled()) {
            clickBackHome();
            waitForSeconds(2); // Esperar navegación
        } else {
            log("Botón Back Home no está habilitado");
        }
    }
    
    // ========== VERIFICACIÓN POST-COMPRA ==========
    
    public boolean verifyReturnedToInventory() {
        clickBackHome();
        waitForSeconds(2);
        
        String currentUrl = getCurrentUrl();
        boolean isInInventory = currentUrl.contains("/inventory");
        
        log("Verificación de retorno a inventario:");
        log("  URL actual: " + currentUrl);
        log("  ¿En inventario? " + isInInventory);
        
        return isInInventory;
    }
    
    // Para verificar que el carrito está vacío después de completar la compra
    public boolean verifyCartIsEmpty() {
        // Verificar si el badge del carrito ya no está visible
        By cartBadge = By.className("shopping_cart_badge");
        boolean badgeNotVisible = !isElementPresent(cartBadge);
        
        log("Verificación de carrito vacío:");
        log("  Badge del carrito no visible: " + badgeNotVisible);
        
        return badgeNotVisible;
    }
    
    // ========== MÉTODOS DE UTILIDAD ==========
    
    public void printConfirmationDetails() {
        System.out.println("=== CONFIRMACIÓN DE COMPRA ===");
        System.out.println("Título: " + getPageTitleText());
        System.out.println("Header: " + getCompleteHeaderText());
        System.out.println("Mensaje: " + getCompleteMessageText());
        System.out.println("Imagen visible: " + isPonyImageDisplayed());
        System.out.println("Botón Back Home habilitado: " + isBackHomeButtonEnabled());
        System.out.println("URL: " + getCurrentUrl());
        System.out.println("==============================");
    }
    
    public boolean isCheckoutSuccessful() {
        return isCheckoutCompleteDisplayed() && 
               validateSuccessPage() && 
               validateCompletePageContent();
    }
    
    // Para testing visual (visual_user podría tener problemas aquí)
    public boolean checkForVisualIssues() {
        try {
            // Verificar si los elementos están visibles pero mal posicionados
            boolean headerVisible = isElementVisible(completeHeader);
            boolean textVisible = isElementVisible(completeText);
            boolean imageVisible = isPonyImageDisplayed();
            boolean buttonVisible = isElementVisible(backHomeButton);
            
            // Si todos están visibles pero hay problemas visuales,
            // esto requeriría visual testing tools como Percy o Applitools
            if (headerVisible && textVisible && imageVisible && buttonVisible) {
                log("Todos los elementos están presentes");
                log("Para detectar problemas visuales se requiere herramienta de visual testing");
                return false; // Asumimos que no hay problemas a menos que se detecten
            } else {
                log("Algunos elementos no están visibles - posible problema visual");
                return true;
            }
        } catch (Exception e) {
            log("Error verificando problemas visuales: " + e.getMessage());
            return true; // Si hay error, asumimos problema visual
        }
    }
}
