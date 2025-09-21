package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.stream.Collectors;

public class CheckoutStepTwoPage extends BasePage {
    
    // ========== LOCALIZADORES ==========
    // Contenedor principal
    private final By checkoutSummaryContainer = By.className("checkout_summary_container");
    private final By cartList = By.className("cart_list");
    
    // Items del carrito
    private final By cartItem = By.className("cart_item");
    private final By inventoryItemName = By.className("inventory_item_name");
    private final By inventoryItemDesc = By.className("inventory_item_desc");
    private final By inventoryItemPrice = By.className("inventory_item_price");
    private final By itemQuantity = By.className("cart_quantity");
    
    // Resumen de costos
    private final By summaryInfo = By.className("summary_info");
    private final By summarySubtotalLabel = By.className("summary_subtotal_label");
    private final By summaryTaxLabel = By.className("summary_tax_label");
    private final By summaryTotalLabel = By.className("summary_total_label");
    
    // Información de pago y envío
    private final By summaryValueLabel = By.className("summary_value_label");
    private final By summaryInfoLabel = By.className("summary_info_label");
    
    // Botones
    private final By cancelButton = By.cssSelector("[data-test='cancel']");
    private final By finishButton = By.cssSelector("[data-test='finish']");
    
    // Título
    private final By pageTitle = By.className("title");
    
    // Constructor
    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }
    
    // ========== MÉTODOS DE VERIFICACIÓN ==========
    
    public boolean isCheckoutStepTwoDisplayed() {
        return isElementVisible(checkoutSummaryContainer) && 
               getCurrentUrl().contains("/checkout-step-two");
    }
    
    public String getPageTitleText() {
        return getText(pageTitle);
    }
    
    public int getItemCount() {
        return findElements(cartItem).size();
    }
    
    // ========== INFORMACIÓN DE PRODUCTOS ==========
    
    public List<String> getAllProductNames() {
        return findElements(inventoryItemName).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public List<String> getAllProductPrices() {
        return findElements(inventoryItemPrice).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public List<String> getAllProductQuantities() {
        return findElements(itemQuantity).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
    
    public boolean verifyProductInSummary(String productName, String expectedPrice) {
        List<WebElement> items = findElements(cartItem);
        for (WebElement item : items) {
            String name = item.findElement(inventoryItemName).getText();
            if (name.equals(productName)) {
                String actualPrice = item.findElement(inventoryItemPrice).getText();
                boolean priceMatch = actualPrice.equals(expectedPrice);
                log("Producto encontrado: " + productName);
                log("  Precio esperado: " + expectedPrice + ", Precio actual: " + actualPrice);
                return priceMatch;
            }
        }
        log("Producto no encontrado en resumen: " + productName);
        return false;
    }
    
    // ========== INFORMACIÓN DE COSTOS ==========
    
    public String getSubtotalText() {
        String fullText = getText(summarySubtotalLabel);
        log("Subtotal completo: " + fullText);
        return fullText;
    }
    
    public double getSubtotalAmount() {
        String subtotalText = getSubtotalText();
        // Formato esperado: "Item total: $29.98"
        String amount = subtotalText.replaceAll("[^0-9.]", "");
        return Double.parseDouble(amount);
    }
    
    public String getTaxText() {
        String fullText = getText(summaryTaxLabel);
        log("Tax completo: " + fullText);
        return fullText;
    }
    
    public double getTaxAmount() {
        String taxText = getTaxText();
        // Formato esperado: "Tax: $2.40"
        String amount = taxText.replaceAll("[^0-9.]", "");
        return Double.parseDouble(amount);
    }
    
    public String getTotalText() {
        String fullText = getText(summaryTotalLabel);
        log("Total completo: " + fullText);
        return fullText;
    }
    
    public double getTotalAmount() {
        String totalText = getTotalText();
        // Formato esperado: "Total: $32.39"
        String amount = totalText.replaceAll("[^0-9.]", "");
        return Double.parseDouble(amount);
    }
    
    // ========== INFORMACIÓN DE PAGO Y ENVÍO ==========
    
    public String getPaymentInformation() {
        List<WebElement> infoLabels = findElements(summaryInfoLabel);
        for (WebElement label : infoLabels) {
            if (label.getText().contains("Payment Information")) {
                // El siguiente elemento debería ser el valor
                WebElement nextElement = label.findElement(
                    By.xpath("following-sibling::div[@class='summary_value_label']"));
                return nextElement.getText();
            }
        }
        return "";
    }
    
    public String getShippingInformation() {
        List<WebElement> infoLabels = findElements(summaryInfoLabel);
        for (WebElement label : infoLabels) {
            if (label.getText().contains("Shipping Information")) {
                // El siguiente elemento debería ser el valor
                WebElement nextElement = label.findElement(
                    By.xpath("following-sibling::div[@class='summary_value_label']"));
                return nextElement.getText();
            }
        }
        return "";
    }
    
    // ========== VALIDACIONES ==========
    
    public boolean validateTotalCalculation() {
        double subtotal = getSubtotalAmount();
        double tax = getTaxAmount();
        double total = getTotalAmount();
        double calculatedTotal = subtotal + tax;
        
        boolean isCorrect = Math.abs(total - calculatedTotal) < 0.01; // Permitir pequeña diferencia por redondeo
        
        log("Validación de cálculo total:");
        log("  Subtotal: $" + subtotal);
        log("  Tax: $" + tax);
        log("  Total esperado: $" + calculatedTotal);
        log("  Total mostrado: $" + total);
        log("  ¿Cálculo correcto? " + isCorrect);
        
        return isCorrect;
    }
    
    public boolean validateTaxCalculation(double expectedTaxRate) {
        double subtotal = getSubtotalAmount();
        double tax = getTaxAmount();
        double calculatedTax = subtotal * expectedTaxRate;
        
        boolean isCorrect = Math.abs(tax - calculatedTax) < 0.01;
        
        log("Validación de cálculo de impuestos:");
        log("  Subtotal: $" + subtotal);
        log("  Tasa esperada: " + (expectedTaxRate * 100) + "%");
        log("  Tax calculado: $" + calculatedTax);
        log("  Tax mostrado: $" + tax);
        log("  ¿Cálculo correcto? " + isCorrect);
        
        return isCorrect;
    }
    
    public double calculateExpectedSubtotal() {
        List<String> prices = getAllProductPrices();
        List<String> quantities = getAllProductQuantities();
        
        double total = 0.0;
        for (int i = 0; i < prices.size(); i++) {
            double price = Double.parseDouble(prices.get(i).replace("$", ""));
            int quantity = Integer.parseInt(quantities.get(i));
            total += price * quantity;
        }
        
        return total;
    }
    
    public boolean validateSubtotalMatchesProducts() {
        double expectedSubtotal = calculateExpectedSubtotal();
        double actualSubtotal = getSubtotalAmount();
        
        boolean matches = Math.abs(expectedSubtotal - actualSubtotal) < 0.01;
        
        log("Validación subtotal vs productos:");
        log("  Subtotal calculado de productos: $" + expectedSubtotal);
        log("  Subtotal mostrado: $" + actualSubtotal);
        log("  ¿Coincide? " + matches);
        
        return matches;
    }
    
    // ========== NAVEGACIÓN ==========
    
    public void clickFinish() {
        click(finishButton);
        log("Click en Finish");
    }
    
    public void clickCancel() {
        click(cancelButton);
        log("Click en Cancel");
    }
    
    public boolean isFinishButtonEnabled() {
        return isElementEnabled(finishButton);
    }
    
    public boolean isCancelButtonEnabled() {
        return isElementEnabled(cancelButton);
    }
    
    // ========== MÉTODOS DE UTILIDAD ==========
    
    public void printOrderSummary() {
        System.out.println("=== RESUMEN DE ORDEN ===");
        System.out.println("Productos:");
        
        List<String> names = getAllProductNames();
        List<String> prices = getAllProductPrices();
        List<String> quantities = getAllProductQuantities();
        
        for (int i = 0; i < names.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + names.get(i));
            System.out.println("     Precio: " + prices.get(i));
            System.out.println("     Cantidad: " + quantities.get(i));
        }
        
        System.out.println("\nCostos:");
        System.out.println("  " + getSubtotalText());
        System.out.println("  " + getTaxText());
        System.out.println("  " + getTotalText());
        
        System.out.println("\nInformación de pago: " + getPaymentInformation());
        System.out.println("Información de envío: " + getShippingInformation());
        System.out.println("=======================");
    }
    
    public boolean areAllSummaryElementsVisible() {
        boolean hasItems = getItemCount() > 0;
        boolean hasSubtotal = isElementVisible(summarySubtotalLabel);
        boolean hasTax = isElementVisible(summaryTaxLabel);
        boolean hasTotal = isElementVisible(summaryTotalLabel);
        boolean hasFinishButton = isElementVisible(finishButton);
        
        log("Elementos del resumen visibles:");
        log("  Items: " + hasItems);
        log("  Subtotal: " + hasSubtotal);
        log("  Tax: " + hasTax);
        log("  Total: " + hasTotal);
        log("  Botón Finish: " + hasFinishButton);
        
        return hasItems && hasSubtotal && hasTax && hasTotal && hasFinishButton;
    }
}
