package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class TestContext {
    private WebDriver driver;
    private String baseURL;
    private String browserName;
    private boolean headless;
    private Map<String, Object> testData;
    
    // Constructor
    public TestContext() {
        this.testData = new HashMap<>();
        loadConfiguration();
    }
    
    // Cargar configuración desde propiedades del sistema o valores por defecto
    private void loadConfiguration() {
        this.browserName = System.getProperty("browser", "chrome").toLowerCase();
        this.headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        this.baseURL = System.getProperty("baseUrl", "https://www.saucedemo.com");
    }
    
    // Inicializar el WebDriver
    public void initializeDriver() {
        switch (browserName) {
            case "chrome":
                initializeChromeDriver();
                break;
            case "firefox":
                initializeFirefoxDriver();
                break;
            case "edge":
                initializeEdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser no soportado: " + browserName);
        }
        
        // Configuración común para todos los navegadores
        configureDriver();
    }
    
    private void initializeChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        
        // Configuraciones adicionales
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-extensions");
        options.addArguments("--window-size=1280,720");
        
        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
        }
        
        // Para debugging opcional
        if (System.getProperty("slowMo") != null) {
            options.addArguments("--slow-mo=" + System.getProperty("slowMo"));
        }
        
        driver = new ChromeDriver(options);
    }
    
    private void initializeFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        
        if (headless) {
            options.addArguments("-headless");
        }
        
        options.addArguments("--width=1280");
        options.addArguments("--height=720");
        
        driver = new FirefoxDriver(options);
    }
    
    private void initializeEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        
        if (headless) {
            options.addArguments("--headless");
        }
        
        options.addArguments("--window-size=1280,720");
        
        driver = new EdgeDriver(options);
    }
    
    private void configureDriver() {
        // Maximizar ventana
        if (!headless) {
            driver.manage().window().maximize();
        }
        
        // Configurar timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        
        // Eliminar cookies
        driver.manage().deleteAllCookies();
    }
    
    // Navegar a una URL
    public void navigateTo(String path) {
        String url;
        if (path.startsWith("http")) {
            url = path;
        } else {
            url = baseURL + (path.startsWith("/") ? path : "/" + path);
        }
        driver.get(url);
    }
    
    // Cerrar el driver
    public void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
    
    // Getters y Setters
    public WebDriver getDriver() {
        return driver;
    }
    
    public String getBaseURL() {
        return baseURL;
    }
    
    public void setBaseURL(String baseURL) {
        this.baseURL = baseURL;
    }
    
    public Map<String, Object> getTestData() {
        return testData;
    }
    
    public void addTestData(String key, Object value) {
        testData.put(key, value);
    }
    
    public Object getTestData(String key) {
        return testData.get(key);
    }
    
    public String getBrowserName() {
        return browserName;
    }
    
    public boolean isHeadless() {
        return headless;
    }
}