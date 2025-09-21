package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    
    // Localizadores
    private final By usernameInput = By.cssSelector("[data-test='username']");
    private final By passwordInput = By.cssSelector("[data-test='password']");
    private final By loginButton = By.cssSelector("[data-test='login-button']");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By errorMessageContainer = By.cssSelector(".error-message-container");
    
    // Localizadores adicionales para validaciones
    private final By loginLogo = By.className("login_logo");
    private final By botImage = By.className("bot_column");
    
    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    // Métodos de página
    public void navigateToLoginPage() {
        driver.get("https://www.saucedemo.com/");
        waitForElementVisible(loginLogo);
        log("Navegando a la página de login");
    }
    
    public void enterUsername(String username) {
        type(usernameInput, username);
        log("Username ingresado: " + username);
    }
    
    public void enterPassword(String password) {
        type(passwordInput, password);
        log("Contraseña ingresada: " + password.replaceAll(".", "*"));
    }
    
    public void clickLoginButton() {
        click(loginButton);
        log("Click en botón de login realizado");
    }
    
    // Método combinado para login completo
    public void performLogin(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    // Métodos de verificación
    public boolean isLoginPageDisplayed() {
        return isElementVisible(loginLogo) && isElementVisible(usernameInput);
    }
    
    public boolean isErrorMessageDisplayed() {
        return isElementVisible(errorMessage);
    }
    
    public String getErrorMessage() {
        if (isErrorMessageDisplayed()) {
            return getText(errorMessage);
        }
        return "";
    }
    
    public boolean verifyErrorMessageContains(String expectedMessage) {
        String actualMessage = getErrorMessage();
        boolean result = actualMessage.contains(expectedMessage);
        log("Mensaje de error esperado: " + expectedMessage);
        log("Mensaje de error actual: " + actualMessage);
        return result;
    }
    
    public boolean isOnLoginPage() {
        String currentUrl = getCurrentUrl();
        boolean result = currentUrl.equals("https://www.saucedemo.com/") || 
                        currentUrl.contains("saucedemo.com");
        log("URL actual: " + currentUrl);
        log("¿Estamos en la página de login? " + result);
        return result;
    }
    
    // Método para cerrar mensaje de error (si tiene botón de cerrar)
    public void closeErrorMessage() {
        By closeButton = By.cssSelector(".error-button");
        if (isElementPresent(closeButton)) {
            click(closeButton);
            log("Mensaje de error cerrado");
        }
    }
    
    // Métodos para obtener valores de campos
    public String getUsernameValue() {
        return getValue(usernameInput);
    }
    
    public String getPasswordValue() {
        return getValue(passwordInput);
    }
    
    // Verificar si los campos están habilitados
    public boolean isUsernameFieldEnabled() {
        return isElementEnabled(usernameInput);
    }
    
    public boolean isPasswordFieldEnabled() {
        return isElementEnabled(passwordInput);
    }
    
    public boolean isLoginButtonEnabled() {
        return isElementEnabled(loginButton);
    }
    
    // Limpiar campos
    public void clearUsername() {
        waitForElementVisible(usernameInput).clear();
    }
    
    public void clearPassword() {
        waitForElementVisible(passwordInput).clear();
    }
    
    public void clearAllFields() {
        clearUsername();
        clearPassword();
    }
}
