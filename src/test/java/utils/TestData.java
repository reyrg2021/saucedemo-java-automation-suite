package utils;

import java.util.HashMap;
import java.util.Map;

public class TestData {
    
    // ========== USUARIOS Y CREDENCIALES ==========
    public static class Users {
        public static final String STANDARD_USER = "standard_user";
        public static final String LOCKED_OUT_USER = "locked_out_user";
        public static final String PROBLEM_USER = "problem_user";
        public static final String PERFORMANCE_GLITCH_USER = "performance_glitch_user";
        public static final String ERROR_USER = "error_user";
        public static final String VISUAL_USER = "visual_user";
        
        public static final String VALID_PASSWORD = "secret_sauce";
        public static final String INVALID_PASSWORD = "wrong_password";
        
        private static final Map<String, UserInfo> USER_INFO = new HashMap<>();
        
        static {
            // Configurar información de cada usuario
            USER_INFO.put(STANDARD_USER, new UserInfo(
                STANDARD_USER, VALID_PASSWORD, true, 
                "Usuario estándar con funcionalidad completa"));
            
            USER_INFO.put(LOCKED_OUT_USER, new UserInfo(
                LOCKED_OUT_USER, VALID_PASSWORD, false, 
                "Usuario bloqueado - no puede iniciar sesión"));
            
            USER_INFO.put(PROBLEM_USER, new UserInfo(
                PROBLEM_USER, VALID_PASSWORD, true, 
                "Usuario con múltiples bugs conocidos"));
            
            USER_INFO.put(PERFORMANCE_GLITCH_USER, new UserInfo(
                PERFORMANCE_GLITCH_USER, VALID_PASSWORD, true, 
                "Usuario con problemas de performance"));
            
            USER_INFO.put(ERROR_USER, new UserInfo(
                ERROR_USER, VALID_PASSWORD, true, 
                "Usuario que genera errores en ciertas funcionalidades"));
            
            USER_INFO.put(VISUAL_USER, new UserInfo(
                VISUAL_USER, VALID_PASSWORD, true, 
                "Usuario con problemas visuales en la UI"));
        }
        
        public static UserInfo getUserInfo(String username) {
            return USER_INFO.get(username);
        }
        
        public static boolean canLogin(String username) {
            UserInfo info = USER_INFO.get(username);
            return info != null && info.canLogin;
        }
    }
    
    // ========== PRODUCTOS ==========
    public static class Products {
        public static final String BACKPACK = "Sauce Labs Backpack";
        public static final String BIKE_LIGHT = "Sauce Labs Bike Light";
        public static final String BOLT_TSHIRT = "Sauce Labs Bolt T-Shirt";
        public static final String FLEECE_JACKET = "Sauce Labs Fleece Jacket";
        public static final String ONESIE = "Sauce Labs Onesie";
        public static final String RED_TSHIRT = "Test.allTheThings() T-Shirt (Red)";
        
        public static final Map<String, ProductInfo> PRODUCT_INFO = new HashMap<>();
        
        static {
            PRODUCT_INFO.put(BACKPACK, new ProductInfo(
                BACKPACK, "$29.99", 29.99, 
                "carry.allTheThings() with the sleek, streamlined Sly Pack"));
            
            PRODUCT_INFO.put(BIKE_LIGHT, new ProductInfo(
                BIKE_LIGHT, "$9.99", 9.99, 
                "A red light isn't the desired state in testing but it sure is handy"));
            
            PRODUCT_INFO.put(BOLT_TSHIRT, new ProductInfo(
                BOLT_TSHIRT, "$15.99", 15.99, 
                "Get your testing superhero on with the Sauce Labs bolt T-shirt"));
            
            PRODUCT_INFO.put(FLEECE_JACKET, new ProductInfo(
                FLEECE_JACKET, "$49.99", 49.99, 
                "It's not every day that you come across a midweight quarter-zip fleece"));
            
            PRODUCT_INFO.put(ONESIE, new ProductInfo(
                ONESIE, "$7.99", 7.99, 
                "Rib snap infant onesie for the junior automation engineer in development"));
            
            PRODUCT_INFO.put(RED_TSHIRT, new ProductInfo(
                RED_TSHIRT, "$15.99", 15.99, 
                "This classic Sauce Labs t-shirt is perfect to wear when cozying up"));
        }
        
        public static ProductInfo getProductInfo(String productName) {
            return PRODUCT_INFO.get(productName);
        }
        
        public static double getProductPrice(String productName) {
            ProductInfo info = PRODUCT_INFO.get(productName);
            return info != null ? info.priceNumeric : 0.0;
        }
    }
    
    // ========== MENSAJES DE ERROR ==========
    public static class ErrorMessages {
        public static final String USERNAME_REQUIRED = "Username is required";
        public static final String PASSWORD_REQUIRED = "Password is required";
        public static final String USER_LOCKED_OUT = "Epic sadface: Sorry, this user has been locked out";
        public static final String INVALID_CREDENTIALS = "Epic sadface: Username and password do not match any user in this service";
        public static final String FIRST_NAME_REQUIRED = "Error: First Name is required";
        public static final String LAST_NAME_REQUIRED = "Error: Last Name is required";
        public static final String POSTAL_CODE_REQUIRED = "Error: Postal Code is required";
    }
    
    // ========== TEXTOS DE CONFIRMACIÓN ==========
    public static class ConfirmationTexts {
        public static final String ORDER_COMPLETE_HEADER = "Thank you for your order!";
        public static final String ORDER_COMPLETE_TEXT = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";
        public static final String CHECKOUT_COMPLETE_TITLE = "Checkout: Complete!";
    }
    
    // ========== DATOS DE FORMULARIO ==========
    public static class FormData {
        public static final String DEFAULT_FIRST_NAME = "John";
        public static final String DEFAULT_LAST_NAME = "Doe";
        public static final String DEFAULT_POSTAL_CODE = "12345";
        
        public static final String ALT_FIRST_NAME = "Jane";
        public static final String ALT_LAST_NAME = "Smith";
        public static final String ALT_POSTAL_CODE = "54321";
    }
    
    // ========== CONFIGURACIÓN DE PRUEBAS ==========
    public static class TestConfig {
        public static final double TAX_RATE = 0.08; // 8% tax
        public static final int TOTAL_PRODUCTS = 6;
        public static final int STANDARD_TIMEOUT = 10; // segundos
        public static final int PERFORMANCE_TIMEOUT = 30; // segundos para performance tests
        
        // Índices de productos que funcionan para problem_user (0-based)
        public static final int[] PROBLEM_USER_WORKING_PRODUCTS = {0, 1, 4};
        
        // Tiempos esperados para performance_glitch_user (en milisegundos)
        public static final long EXPECTED_LOGIN_TIME = 2000;
        public static final long EXPECTED_ACTION_TIME = 1000;
    }
    
    // ========== CLASES AUXILIARES ==========
    
    public static class UserInfo {
        public final String username;
        public final String password;
        public final boolean canLogin;
        public final String description;
        
        public UserInfo(String username, String password, boolean canLogin, String description) {
            this.username = username;
            this.password = password;
            this.canLogin = canLogin;
            this.description = description;
        }
    }
    
    public static class ProductInfo {
        public final String name;
        public final String priceString;
        public final double priceNumeric;
        public final String description;
        
        public ProductInfo(String name, String priceString, double priceNumeric, String description) {
            this.name = name;
            this.priceString = priceString;
            this.priceNumeric = priceNumeric;
            this.description = description;
        }
    }
    
    // ========== MÉTODOS DE UTILIDAD ==========
    
    public static Map<String, String> getValidLoginCredentials() {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("username", Users.STANDARD_USER);
        credentials.put("password", Users.VALID_PASSWORD);
        return credentials;
    }
    
    public static Map<String, String> getInvalidLoginCredentials() {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("username", "invalid_user");
        credentials.put("password", "invalid_password");
        return credentials;
    }
    
    public static Map<String, String> getCheckoutFormData() {
        Map<String, String> formData = new HashMap<>();
        formData.put("firstName", FormData.DEFAULT_FIRST_NAME);
        formData.put("lastName", FormData.DEFAULT_LAST_NAME);
        formData.put("postalCode", FormData.DEFAULT_POSTAL_CODE);
        return formData;
    }
    
    public static double calculateTotalWithTax(double subtotal) {
        double tax = subtotal * TestConfig.TAX_RATE;
        return Math.round((subtotal + tax) * 100.0) / 100.0; // Redondear a 2 decimales
    }
    
    public static boolean isUserWithBugs(String username) {
        return username.equals(Users.PROBLEM_USER) || 
               username.equals(Users.ERROR_USER) || 
               username.equals(Users.VISUAL_USER);
    }
    
    public static boolean hasPerformanceIssues(String username) {
        return username.equals(Users.PERFORMANCE_GLITCH_USER);
    }
    
    public static boolean hasCheckoutBug(String username) {
        return username.equals(Users.PROBLEM_USER) || 
               username.equals(Users.ERROR_USER);
    }
}
