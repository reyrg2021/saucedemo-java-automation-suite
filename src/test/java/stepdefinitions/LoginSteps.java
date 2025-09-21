package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.jupiter.api.Assertions;
import pages.LoginPage;
import utils.TestContext;

public class LoginSteps {
    
    private TestContext testContext;
    private LoginPage loginPage;
    
    // Constructor para inyección de dependencias con PicoContainer
    public LoginSteps(TestContext testContext) {
        this.testContext = testContext;
        this.loginPage = new LoginPage(testContext.getDriver());
    }
    
    @Given("que el usuario está en la página de login de Saucedemo")
    public void queElUsuarioEstaEnLaPaginaDeLoginDeSaucedemo() {
        testContext.navigateTo("/");
        System.out.println("DEBUG: URL después de navegar: " + testContext.getDriver().getCurrentUrl());
        Assertions.assertTrue(loginPage.isLoginPageDisplayed(), 
            "La página de login no se muestra correctamente");
    }
    
    @When("el usuario ingresa el username {string}")
    public void elUsuarioIngresaElUsername(String username) {
        loginPage.enterUsername(username);
        System.out.println("DEBUG: Username ingresado: " + username);
    }
    
    @When("el usuario ingresa la contraseña {string}")
    public void elUsuarioIngresaLaContrasena(String password) {
        loginPage.enterPassword(password);
        System.out.println("DEBUG: Contraseña ingresada: " + password.replaceAll(".", "*"));
    }
    
    @When("el usuario inicia la sesión en el botón de login")
    public void elUsuarioIniciaLaSesionEnElBotonDeLogin() {
        loginPage.clickLoginButton();
        System.out.println("DEBUG: Click en botón Ingresar realizado");
    }
    
    @Then("el usuario está en la página de inicio de Saucedemo")
    public void elUsuarioEstaEnLaPaginaDeInicioDeSaucedemo() {
        // Esperar un momento para que la página cargue
        try {
            Thread.sleep(2000); // Espera de 2 segundos
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String currentUrl = testContext.getDriver().getCurrentUrl();
        System.out.println("DEBUG: URL actual después del login: " + currentUrl);
        
        // Verificar que estamos en la página de inventario
        Assertions.assertTrue(currentUrl.contains("/inventory"), 
            "No se redirigió a la página de inventario. URL actual: " + currentUrl);
        
        System.out.println("DEBUG: Navegación a inventario completada");
    }
    
    @Then("el usuario ve un mensaje error como {string}")
    public void elUsuarioVeUnMensajeErrorComo(String mensajeEsperado) {
        // Esperar un momento para que aparezca el mensaje de error
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        Assertions.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "No se muestra ningún mensaje de error");
        
        boolean contieneTexto = loginPage.verifyErrorMessageContains(mensajeEsperado);
        Assertions.assertTrue(contieneTexto, 
            "El mensaje de error no contiene el texto esperado: " + mensajeEsperado);
        
        System.out.println("DEBUG: Mensaje de error verificado: " + mensajeEsperado);
    }
    
    @Then("el usuario se mantiene en la página de login de Saucedemo")
    public void elUsuarioSeMantieneEnLaPaginaDeLoginDeSaucedemo() {
        String currentUrl = testContext.getDriver().getCurrentUrl();
        System.out.println("DEBUG: URL actual: " + currentUrl);
        
        Assertions.assertTrue(loginPage.isOnLoginPage(), 
            "El usuario no está en la página de login. URL actual: " + currentUrl);
        
        System.out.println("DEBUG: Usuario permanece en la página de login");
    }
    
    // Steps adicionales que podrías necesitar
    
    @When("el usuario ingresa credenciales válidas")
    public void elUsuarioIngresaCredencialesValidas() {
        loginPage.performLogin("standard_user", "secret_sauce");
    }
    
    @When("el usuario ingresa credenciales inválidas")
    public void elUsuarioIngresaCredencialesInvalidas() {
        loginPage.performLogin("invalid_user", "invalid_password");
    }
    
    @Then("el usuario puede ver el campo de username")
    public void elUsuarioPuedeVerElCampoDeUsername() {
        Assertions.assertTrue(loginPage.isUsernameFieldEnabled(), 
            "El campo de username no está habilitado");
    }
    
    @Then("el usuario puede ver el campo de password")
    public void elUsuarioPuedeVerElCampoDePassword() {
        Assertions.assertTrue(loginPage.isPasswordFieldEnabled(), 
            "El campo de password no está habilitado");
    }
}