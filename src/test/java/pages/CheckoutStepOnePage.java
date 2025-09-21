package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

public class CheckoutStepOnePage extends BasePage {
    
    // ========== LOCALIZADORES ==========
    // Contenedor principal
    private final By checkoutInfoContainer = By.className("checkout_info_container");
    
    // Campos del formulario
    private final By firstNameInput = By.cssSelector("[data-test='firstName']");
    private final By lastNameInput = By.cssSelector("[data-test='lastName']");
    private final By postalCodeInput = By.cssSelector("[data-test='postalCode']");
    
    // Botones
    private final By cancelButton = By.cssSelector("[data-test='cancel']");
    private final By continueButton = By.cssSelector("[data-test='continue']");
    
    // Errores
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By errorButton = By.className("error-button");
    
    // Título
    private final By pageTitle = By.className("title");
    
    // Constructor
    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }
    
    // ========== MÉTODOS DE VERIFICACIÓN ==========
    
    public boolean isCheckoutStepOneDisplayed() {
        return isElementVisible(checkoutInfoContainer) && 
               getCurrentUrl().contains("/checkout-step-one");
    }
    
    public String getPageTitleText() {
        return getText(pageTitle);
    }
    
    public boolean isErrorMessageDisplayed() {
        return isElementVisible(errorMessage);
    }
    
    public String getErrorMessageText() {
        if (isErrorMessageDisplayed()) {
            return getText(errorMessage);
        }
        return "";
    }
    
    // ========== MÉTODOS DE FORMULARIO ==========
    
    public void enterFirstName(String firstName) {
        type(firstNameInput, firstName);
        log("Nombre ingresado: " + firstName);
    }
    
    public void enterLastName(String lastName) {
        type(lastNameInput, lastName);
        log("Apellido ingresado: " + lastName);
    }
    
    public void enterPostalCode(String postalCode) {
        type(postalCodeInput, postalCode);
        log("Código postal ingresado: " + postalCode);
    }
    
    public void fillCheckoutForm(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        log("Formulario de checkout completado");
    }
    
    // Método especial para problem_user y error_user donde Last Name tiene problemas
    public void fillCheckoutFormWithBugWorkaround(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        
        // Intentar ingresar apellido (puede redirigir al campo de nombre)
        try {
            WebElement lastNameField = waitForElementVisible(lastNameInput);
            lastNameField.click();
            
            // Verificar si el focus realmente está en el campo correcto
            WebElement activeElement = driver.switchTo().activeElement();
            String activeId = activeElement.getAttribute("data-test");
            
            if ("firstName".equals(activeId)) {
                log("BUG DETECTADO: Click en Last Name redirige a First Name");
                // Intentar workaround con JavaScript
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].value = arguments[1];", 
                               driver.findElement(lastNameInput), lastName);
                log("Apellido ingresado mediante JavaScript: " + lastName);
            } else {
                lastNameField.sendKeys(lastName);
                log("Apellido ingresado normalmente: " + lastName);
            }
        } catch (Exception e) {
            log("Error al ingresar apellido: " + e.getMessage());
            // Intentar con JavaScript como último recurso
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("document.querySelector('[data-test=\"lastName\"]').value = '" + lastName + "';");
        }
        
        enterPostalCode(postalCode);
    }
    
    // ========== VALIDACIONES ==========
    
    public boolean areAllFieldsEnabled() {
        boolean firstNameEnabled = isElementEnabled(firstNameInput);
        boolean lastNameEnabled = isElementEnabled(lastNameInput);
        boolean postalCodeEnabled = isElementEnabled(postalCodeInput);
        
        log("Estado de campos:");
        log("  First Name: " + (firstNameEnabled ? "Habilitado" : "Deshabilitado"));
        log("  Last Name: " + (lastNameEnabled ? "Habilitado" : "Deshabilitado"));
        log("  Postal Code: " + (postalCodeEnabled ? "Habilitado" : "Deshabilitado"));
        
        return firstNameEnabled && lastNameEnabled && postalCodeEnabled;
    }
    
    public boolean isFirstNameEmpty() {
        return getValue(firstNameInput).isEmpty();
    }
    
    public boolean isLastNameEmpty() {
        return getValue(lastNameInput).isEmpty();
    }
    
    public boolean isPostalCodeEmpty() {
        return getValue(postalCodeInput).isEmpty();
    }
    
    public boolean areAllFieldsEmpty() {
        return isFirstNameEmpty() && isLastNameEmpty() && isPostalCodeEmpty();
    }
    
    public boolean validateRequiredFields() {
        // Intentar continuar sin llenar campos
        clickContinue();
        waitForSeconds(1);
        
        if (isErrorMessageDisplayed()) {
            String error = getErrorMessageText();
            log("Error de validación: " + error);
            return true; // Las validaciones están funcionando
        }
        return false; // No hay validaciones (problema)
    }
    
    // ========== NAVEGACIÓN ==========
    
    public void clickContinue() {
        click(continueButton);
        log("Click en Continue");
    }
    
    public void clickCancel() {
        click(cancelButton);
        log("Click en Cancel");
    }
    
    public void closeErrorMessage() {
        if (isElementVisible(errorButton)) {
            click(errorButton);
            log("Mensaje de error cerrado");
        }
    }
    
    // ========== VERIFICACIÓN DE BUGS ==========
    
    // Para problem_user y error_user - verificar bug del campo Last Name
    public boolean verifyLastNameFieldBug() {
        // Limpiar campos primero
        clearAllFields();
        
        // Hacer click en el campo Last Name
        WebElement lastNameField = waitForElementClickable(lastNameInput);
        lastNameField.click();
        
        // Verificar qué campo tiene el focus
        WebElement activeElement = driver.switchTo().activeElement();
        String activeFieldTest = activeElement.getAttribute("data-test");
        
        boolean hasBug = "firstName".equals(activeFieldTest);
        
        if (hasBug) {
            log("BUG CONFIRMADO: Click en Last Name redirige a First Name");
        } else {
            log("Campo Last Name funciona correctamente");
        }
        
        return hasBug;
    }
    
    // Intentar diferentes métodos para llenar el campo problemático
    public boolean tryAlternativeLastNameInput(String lastName) {
        try {
            // Método 1: JavaScript directo
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].value = arguments[1];", 
                           driver.findElement(lastNameInput), lastName);
            
            String value = getValue(lastNameInput);
            if (value.equals(lastName)) {
                log("Método JavaScript funcionó para Last Name");
                return true;
            }
            
            // Método 2: Actions class (si lo anterior falla)
            actions.moveToElement(driver.findElement(lastNameInput))
                   .click()
                   .sendKeys(lastName)
                   .perform();
            
            value = getValue(lastNameInput);
            if (value.equals(lastName)) {
                log("Método Actions funcionó para Last Name");
                return true;
            }
            
        } catch (Exception e) {
            log("Error en métodos alternativos: " + e.getMessage());
        }
        
        return false;
    }
    
    // ========== MÉTODOS DE UTILIDAD ==========
    
    public void clearAllFields() {
        waitForElementVisible(firstNameInput).clear();
        waitForElementVisible(lastNameInput).clear();
        waitForElementVisible(postalCodeInput).clear();
        log("Todos los campos limpiados");
    }
    
    public String getFirstNameValue() {
        return getValue(firstNameInput);
    }
    
    public String getLastNameValue() {
        return getValue(lastNameInput);
    }
    
    public String getPostalCodeValue() {
        return getValue(postalCodeInput);
    }
    
    public void printFormValues() {
        System.out.println("=== VALORES DEL FORMULARIO ===");
        System.out.println("First Name: " + getFirstNameValue());
        System.out.println("Last Name: " + getLastNameValue());
        System.out.println("Postal Code: " + getPostalCodeValue());
        System.out.println("=============================");
    }
}
