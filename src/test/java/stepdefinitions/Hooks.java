package stepdefinitions;

import io.cucumber.java.*;
import io.qameta.allure.*;
import utils.TestContext;
import utils.ScreenshotHelper;
import utils.VideoRecordingHelper;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

public class Hooks {
    
    private TestContext testContext;
    private ScreenshotHelper screenshotHelper;
    private VideoRecordingHelper videoHelper;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    
    public Hooks(TestContext testContext) {
        this.testContext = testContext;
        this.videoHelper = new VideoRecordingHelper();
    }
    
    @Before(order = 0)
    public void generalSetup(Scenario scenario) {
        System.out.println("========== INICIANDO ESCENARIO ==========");
        System.out.println("Escenario: " + scenario.getName());
        System.out.println("Tags: " + scenario.getSourceTagNames());
        
        // Configurar Allure SIN usar anotaciones problemáticas
        setupAllureLabelsSimple(scenario);
        createEnvironmentProperties();
        
        // Inicializar driver
        testContext.initializeDriver();
        
        // Inicializar helpers
        screenshotHelper = new ScreenshotHelper(testContext.getDriver(), videoHelper);
        
        // Iniciar video recording
        if (videoHelper.isRecordingEnabled()) {
            String videoName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
            videoHelper.startRecording(videoName);
        }
        
        // Guardar datos del escenario
        testContext.addTestData("scenarioName", scenario.getName());
        testContext.addTestData("scenarioStartTime", LocalDateTime.now());
        
        System.out.println("Browser: " + testContext.getBrowserName());
        System.out.println("Base URL: " + testContext.getBaseURL());
        System.out.println("========================================");
    }
    
    @Before(value = "@requiere-login", order = 1)
    public void setupWithAutoLogin(Scenario scenario) {
        System.out.println("Ejecutando auto-login para escenario con @requiere-login");
        performAutoLogin();
    }
    
    @AfterStep
    public void afterStep(Scenario scenario) {
        if (screenshotHelper != null) {
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
            String timestamp = LocalDateTime.now().format(formatter);
            String screenshotName = "step-" + scenarioName + "-" + timestamp;
            
            screenshotHelper.takeScreenshot(screenshotName, true);
            
            // Si el paso falla, adjuntar screenshot SIN usar Allure.addAttachment
            if (scenario.isFailed()) {
                byte[] screenshot = screenshotHelper.takeScreenshotAsBytes();
                scenario.attach(screenshot, "image/png", screenshotName);
            }
        }
    }
    
    @After(order = 1)
    public void handleTestResults(Scenario scenario) {
        if (scenario.isFailed() && screenshotHelper != null) {
            System.out.println("ERROR: Escenario fallido: " + scenario.getName());
            
            // Screenshot de error
            String screenshotName = "FAILED-" + scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
            screenshotHelper.takeScreenshot(screenshotName, true);
            
            // Adjuntar SOLO a Cucumber, NO a Allure directamente
            byte[] screenshot = screenshotHelper.takeScreenshotAsBytes();
            scenario.attach(screenshot, "image/png", "Screenshot de fallo");
            
        } else if (!scenario.isFailed()) {
            System.out.println("EXITO: Escenario exitoso: " + scenario.getName());
        }
        
        // Manejar video recording
        handleVideoRecording(scenario);
    }
    
    @After(order = 0)
    public void tearDown(Scenario scenario) {
        // Calcular duración
        LocalDateTime startTime = (LocalDateTime) testContext.getTestData("scenarioStartTime");
        if (startTime != null) {
            LocalDateTime endTime = LocalDateTime.now();
            long duration = java.time.Duration.between(startTime, endTime).getSeconds();
            System.out.println("Duración del escenario: " + duration + " segundos");
        }
        
        // Cerrar driver
        if (testContext.getDriver() != null) {
            testContext.closeDriver();
            System.out.println("Driver cerrado correctamente");
        }
        
        System.out.println("========== ESCENARIO FINALIZADO ==========\n");
    }
    
    // MÉTODO SIMPLIFICADO SIN CONFLICTOS
    private void setupAllureLabelsSimple(Scenario scenario) {
        try {
            // Solo labels básicos sin usar API problemática
            for (String tag : scenario.getSourceTagNames()) {
                String cleanTag = tag.replace("@", "");
                
                // Mapear tags básicos
                if (cleanTag.contains("smoke")) {
                    // Usar API estática simple
                    System.setProperty("allure.label.epic", "Smoke Testing");
                } else if (cleanTag.contains("user")) {
                    System.setProperty("allure.label.epic", "User Testing");
                } else if (cleanTag.contains("e2e")) {
                    System.setProperty("allure.label.epic", "End-to-End Testing");
                }
            }
            
        } catch (Exception e) {
            System.err.println("Warning: Error configurando labels de Allure: " + e.getMessage());
            // No fallar el test por esto
        }
    }
    
    private void performAutoLogin() {
        try {
            System.out.println("Iniciando login automático...");
            
            testContext.navigateTo("/");
            Thread.sleep(2000);
            
            var driver = testContext.getDriver();
            
            driver.findElement(org.openqa.selenium.By.cssSelector("[data-test='username']"))
                  .sendKeys("standard_user");
            driver.findElement(org.openqa.selenium.By.cssSelector("[data-test='password']"))
                  .sendKeys("secret_sauce");
            driver.findElement(org.openqa.selenium.By.cssSelector("[data-test='login-button']"))
                  .click();
            
            Thread.sleep(3000);
            
            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("/inventory")) {
                System.out.println("Login automático completado exitosamente");
            } else {
                System.out.println("Advertencia - No se llegó a inventario: " + currentUrl);
            }
            
        } catch (Exception e) {
            System.err.println("Error en login automático: " + e.getMessage());
            throw new RuntimeException("Fallo en el login automático", e);
        }
    }
    
    private void handleVideoRecording(Scenario scenario) {
        if (videoHelper.isRecordingEnabled()) {
            String videoPath = videoHelper.stopRecording();
            
            if (videoPath != null) {
                String finalVideoPath = videoHelper.organizeVideo(videoPath, !scenario.isFailed());
                
                if (scenario.isFailed()) {
                    System.out.println("Evidencia visual conservada para test fallido: " + finalVideoPath);
                } else {
                    System.out.println("Evidencia visual conservada para test exitoso: " + finalVideoPath);
                }
            }
        }
    }
    
    private void createEnvironmentProperties() {
        try {
            Properties props = new Properties();
            props.setProperty("Browser", System.getProperty("browser", "chrome"));
            props.setProperty("Headless", System.getProperty("headless", "false"));
            props.setProperty("Base.URL", System.getProperty("baseUrl", "https://www.saucedemo.com"));
            props.setProperty("Video.Recording", String.valueOf(videoHelper.isRecordingEnabled()));
            props.setProperty("Java.Version", System.getProperty("java.version"));
            props.setProperty("OS", System.getProperty("os.name"));
            props.setProperty("Test.Framework", "Cucumber + Selenium + JUnit5");
            props.setProperty("Execution.Time", LocalDateTime.now().toString());
            
            Files.createDirectories(Paths.get("target/allure-results"));
            
            try (FileWriter writer = new FileWriter("target/allure-results/environment.properties")) {
                props.store(writer, "Environment Information for Allure Report");
            }
        } catch (IOException e) {
            System.err.println("Error creando environment.properties: " + e.getMessage());
        }
    }
}