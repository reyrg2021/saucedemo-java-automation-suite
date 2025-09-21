package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class ScreenshotHelper {
    
    private WebDriver driver;
    private static final String SCREENSHOT_DIR = "reports/screenshots/";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");
    private VideoRecordingHelper videoHelper;
    
    // Contador para evitar nombres duplicados
    private static final AtomicInteger counter = new AtomicInteger(1);
    
    public ScreenshotHelper(WebDriver driver) {
        this.driver = driver;
        createScreenshotDirectory();
    }
    
    public ScreenshotHelper(WebDriver driver, VideoRecordingHelper videoHelper) {
        this.driver = driver;
        this.videoHelper = videoHelper;
        createScreenshotDirectory();
    }
    
    public void setVideoHelper(VideoRecordingHelper videoHelper) {
        this.videoHelper = videoHelper;
    }
    
    private void createScreenshotDirectory() {
        try {
            Files.createDirectories(Paths.get(SCREENSHOT_DIR));
            System.out.println("Directorio de screenshots creado: " + SCREENSHOT_DIR);
        } catch (Exception e) {
            System.err.println("Error creando directorio de screenshots: " + e.getMessage());
        }
    }
    
    public String takeScreenshot(String name) {
        return takeScreenshot(name, false);
    }
    
    public String takeScreenshot(String name, boolean notifyVideo) {
        try {
            // Crear timestamp único con milisegundos y contador
            String timestamp = LocalDateTime.now().format(formatter);
            int count = counter.getAndIncrement();
            String fileName = name + "_" + timestamp + "_" + String.format("%03d", count) + ".png";
            String fullPath = SCREENSHOT_DIR + fileName;
            
            // Verificar que el driver esté disponible
            if (driver == null) {
                System.err.println("Error: WebDriver es null, no se puede tomar screenshot");
                return null;
            }
            
            // Tomar screenshot
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            
            // Verificar que el archivo de screenshot se creó
            if (!screenshotFile.exists()) {
                System.err.println("Error: No se pudo crear el archivo de screenshot temporal");
                return null;
            }
            
            // Crear directorio de destino si no existe
            Files.createDirectories(Paths.get(fullPath).getParent());
            
            // Copiar archivo con REPLACE_EXISTING para evitar conflictos
            Files.copy(screenshotFile.toPath(), Paths.get(fullPath), StandardCopyOption.REPLACE_EXISTING);
            
            // Verificar que el archivo se copió correctamente
            if (Files.exists(Paths.get(fullPath))) {
                System.out.println("Screenshot tomado: " + fileName);
                
                // Notificar al VideoRecordingHelper si está habilitado
                if (notifyVideo && videoHelper != null) {
                    videoHelper.captureScreenshot(fullPath);
                }
                
                // Limpiar archivo temporal
                try {
                    screenshotFile.delete();
                } catch (Exception e) {
                    // No es crítico si no se puede eliminar el temporal
                }
                
                return fullPath;
            } else {
                System.err.println("Error: No se pudo guardar el screenshot en: " + fullPath);
                return null;
            }
            
        } catch (Exception e) {
            System.err.println("Error tomando screenshot '" + name + "': " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    public byte[] takeScreenshotAsBytes() {
        try {
            if (driver == null) {
                System.err.println("Error: WebDriver es null para screenshot como bytes");
                return new byte[0];
            }
            
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            System.err.println("Error tomando screenshot como bytes: " + e.getMessage());
            return new byte[0];
        }
    }
    
    public String takeErrorScreenshot(String testName, String errorMessage) {
        String screenshotName = "ERROR_" + testName + "_" + errorMessage.replaceAll("[^a-zA-Z0-9]", "_");
        return takeScreenshot(screenshotName, true);
    }
    
    // Método de utilidad para verificar el estado del helper
    public boolean isDriverAvailable() {
        return driver != null;
    }
    
    // Método para limpiar screenshots antiguos (opcional)
    public void cleanupOldScreenshots(int maxFiles) {
        try {
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (screenshotDir.exists() && screenshotDir.isDirectory()) {
                File[] files = screenshotDir.listFiles((dir, name) -> name.endsWith(".png"));
                if (files != null && files.length > maxFiles) {
                    // Ordenar por fecha de modificación (más antiguos primero)
                    java.util.Arrays.sort(files, (a, b) -> Long.compare(a.lastModified(), b.lastModified()));
                    
                    // Eliminar archivos más antiguos
                    int filesToDelete = files.length - maxFiles;
                    for (int i = 0; i < filesToDelete; i++) {
                        if (files[i].delete()) {
                            System.out.println("Screenshot antiguo eliminado: " + files[i].getName());
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error limpiando screenshots antiguos: " + e.getMessage());
        }
    }
}