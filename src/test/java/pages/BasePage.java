package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;
import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait shortWait;
    protected WebDriverWait longWait;
    protected Actions actions;
    
    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.longWait = new WebDriverWait(driver, Duration.ofSeconds(30));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }
    
    // Métodos de espera
    protected WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    protected WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    protected WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    protected boolean waitForElementNotVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            return false;
        }
    }
    
    // Métodos de interacción
    protected void click(By locator) {
        waitForElementClickable(locator).click();
    }
    
    protected void type(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }
    
    protected void typeWithoutClear(By locator, String text) {
        waitForElementVisible(locator).sendKeys(text);
    }
    
    protected String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }
    
    protected String getValue(By locator) {
        return waitForElement(locator).getAttribute("value");
    }
    
    // Métodos de verificación
    protected boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    protected boolean isElementVisible(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    protected boolean isElementEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    // Métodos de JavaScript
    protected void clickWithJS(By locator) {
        WebElement element = waitForElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
    
    protected void scrollToElement(By locator) {
        WebElement element = waitForElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    protected void scrollToTop() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");
    }
    
    protected void scrollToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
    
    // Métodos de navegación
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    public void refreshPage() {
        driver.navigate().refresh();
    }
    
    public void navigateBack() {
        driver.navigate().back();
    }
    
    public void navigateForward() {
        driver.navigate().forward();
    }
    
    // Métodos para múltiples elementos
    protected List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }
    
    protected int getElementCount(By locator) {
        return findElements(locator).size();
    }
    
    // Métodos de Actions
    protected void hoverOverElement(By locator) {
        WebElement element = waitForElementVisible(locator);
        actions.moveToElement(element).perform();
    }
    
    protected void doubleClick(By locator) {
        WebElement element = waitForElementClickable(locator);
        actions.doubleClick(element).perform();
    }
    
    protected void rightClick(By locator) {
        WebElement element = waitForElementClickable(locator);
        actions.contextClick(element).perform();
    }
    
    // Espera personalizada
    protected void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // Método para debug
    protected void log(String message) {
        System.out.println("DEBUG: " + message);
    }
}