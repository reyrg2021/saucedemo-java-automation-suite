package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.util.ArrayList;
import java.util.List;

/**
 * VideoRecordingHelper - Solución Simple para Selenium
 * 
 * Este helper crea evidencia visual mediante:
 * 1. Screenshots periódicos durante la prueba
 * 2. Archivo HTML que muestra las screenshots como "video"
 * 3. Información detallada de la ejecución
 * 
 * Es más confiable que intentar grabar video real con FFmpeg.
 */
public class VideoRecordingHelper {
    
    private boolean recordingEnabled;
    private String currentTestName;
    private String currentSessionDir;
    private static final String VIDEO_DIR = "reports/videos/";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    
    // Configuración
    private boolean alwaysKeepVideos;
    private int maxVideosToKeep;
    private List<String> screenshots;
    private long startTime;
    
    public VideoRecordingHelper() {
        this.recordingEnabled = Boolean.parseBoolean(System.getProperty("video.recording.enabled", "false"));
        this.alwaysKeepVideos = Boolean.parseBoolean(System.getProperty("video.always.keep", "true"));
        this.maxVideosToKeep = Integer.parseInt(System.getProperty("video.max.keep", "50"));
        this.screenshots = new ArrayList<>();
        
        createVideoDirectory();
        
        if (recordingEnabled) {
            System.out.println("🎥 Sistema de evidencia visual habilitado");
            System.out.println("📸 Se capturarán screenshots periódicos durante las pruebas");
        }
    }
    
    private void createVideoDirectory() {
        try {
            Files.createDirectories(Paths.get(VIDEO_DIR));
            Files.createDirectories(Paths.get(VIDEO_DIR + "passed"));
            Files.createDirectories(Paths.get(VIDEO_DIR + "failed"));
        } catch (Exception e) {
            System.err.println("Error creando directorios de videos: " + e.getMessage());
        }
    }
    
    public void startRecording(String testName) {
        if (!recordingEnabled) {
            return;
        }
        
        try {
            String timestamp = LocalDateTime.now().format(formatter);
            this.currentTestName = testName.replaceAll("[^a-zA-Z0-9]", "_");
            this.currentSessionDir = VIDEO_DIR + "session_" + currentTestName + "_" + timestamp;
            this.startTime = System.currentTimeMillis();
            this.screenshots.clear();
            
            // Crear directorio para esta sesión
            Files.createDirectories(Paths.get(currentSessionDir));
            
            System.out.println("🎥 Iniciando captura de evidencia visual: " + currentTestName);
            
        } catch (Exception e) {
            System.err.println("❌ Error iniciando captura: " + e.getMessage());
            recordingEnabled = false;
        }
    }
    
    /**
     * Captura un screenshot durante la ejecución
     * Este método debe ser llamado desde el TestContext o ScreenshotHelper
     */
    public void captureScreenshot(String screenshotPath) {
        if (!recordingEnabled || currentSessionDir == null) {
            return;
        }
        
        try {
            // Copiar screenshot al directorio de la sesión
            String fileName = Paths.get(screenshotPath).getFileName().toString();
            String sessionScreenshot = currentSessionDir + "/" + fileName;
            
            if (Files.exists(Paths.get(screenshotPath))) {
                Files.copy(Paths.get(screenshotPath), Paths.get(sessionScreenshot));
                screenshots.add(sessionScreenshot);
                System.out.println("📸 Screenshot capturado para video: " + fileName);
            }
            
        } catch (Exception e) {
            System.err.println("Error capturando screenshot para video: " + e.getMessage());
        }
    }
    
    public String stopRecording() {
        if (!recordingEnabled || currentSessionDir == null) {
            return null;
        }
        
        try {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            // Crear el "video" como página HTML
            String videoPath = createHtmlVideo(duration);
            
            System.out.println("🎥 Evidencia visual completada: " + videoPath);
            System.out.println("📊 Duración: " + (duration / 1000) + " segundos");
            System.out.println("📸 Screenshots capturados: " + screenshots.size());
            
            return videoPath;
            
        } catch (Exception e) {
            System.err.println("❌ Error completando evidencia visual: " + e.getMessage());
            return null;
        } finally {
            // Limpiar variables de sesión
            currentSessionDir = null;
            currentTestName = null;
            screenshots.clear();
        }
    }
    
    private String createHtmlVideo(long duration) throws IOException {
        String videoPath = currentSessionDir + "/video_evidence.html";
        
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n<html lang='es'>\n<head>\n");
        html.append("<meta charset='UTF-8'>\n");
        html.append("<meta name='viewport' content='width=device-width, initial-scale=1.0'>\n");
        html.append("<title>Evidencia Visual - ").append(currentTestName).append("</title>\n");
        html.append("<style>\n");
        html.append("body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }\n");
        html.append(".container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }\n");
        html.append(".header { text-align: center; margin-bottom: 30px; padding: 20px; background: #4CAF50; color: white; border-radius: 5px; }\n");
        html.append(".info { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 15px; margin-bottom: 30px; }\n");
        html.append(".info-card { background: #e8f5e8; padding: 15px; border-radius: 5px; border-left: 4px solid #4CAF50; }\n");
        html.append(".screenshots { display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 20px; }\n");
        html.append(".screenshot-card { background: white; border: 1px solid #ddd; border-radius: 5px; overflow: hidden; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }\n");
        html.append(".screenshot-card img { width: 100%; height: auto; display: block; }\n");
        html.append(".screenshot-card .caption { padding: 10px; background: #f9f9f9; font-size: 12px; color: #666; }\n");
        html.append(".no-screenshots { text-align: center; padding: 40px; color: #666; background: #f9f9f9; border-radius: 5px; }\n");
        html.append("</style>\n</head>\n<body>\n");
        
        // Header
        html.append("<div class='container'>\n");
        html.append("<div class='header'>\n");
        html.append("<h1>🎥 Evidencia Visual de Prueba</h1>\n");
        html.append("<h2>").append(currentTestName).append("</h2>\n");
        html.append("</div>\n");
        
        // Información de la prueba
        html.append("<div class='info'>\n");
        html.append("<div class='info-card'><strong>📅 Fecha:</strong><br>").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))).append("</div>\n");
        html.append("<div class='info-card'><strong>⏱️ Duración:</strong><br>").append(duration / 1000).append(" segundos</div>\n");
        html.append("<div class='info-card'><strong>📸 Screenshots:</strong><br>").append(screenshots.size()).append(" capturas</div>\n");
        html.append("<div class='info-card'><strong>🌐 Navegador:</strong><br>").append(System.getProperty("browser", "Chrome")).append("</div>\n");
        html.append("</div>\n");
        
        // Screenshots
        if (screenshots.isEmpty()) {
            html.append("<div class='no-screenshots'>\n");
            html.append("<h3>📸 No se capturaron screenshots durante esta prueba</h3>\n");
            html.append("<p>Para ver evidencia visual, asegúrate de que los screenshots se estén generando correctamente.</p>\n");
            html.append("</div>\n");
        } else {
            html.append("<h3>📸 Capturas de la Ejecución</h3>\n");
            html.append("<div class='screenshots'>\n");
            
            for (int i = 0; i < screenshots.size(); i++) {
                String screenshot = screenshots.get(i);
                String fileName = Paths.get(screenshot).getFileName().toString();
                String relativePath = "./" + fileName;
                
                html.append("<div class='screenshot-card'>\n");
                html.append("<img src='").append(relativePath).append("' alt='Screenshot ").append(i + 1).append("' onclick='window.open(this.src)'>\n");
                html.append("<div class='caption'>📸 Captura ").append(i + 1).append(" - ").append(fileName).append("</div>\n");
                html.append("</div>\n");
            }
            
            html.append("</div>\n");
        }
        
        // Footer
        html.append("<div style='margin-top: 30px; text-align: center; color: #666; font-size: 12px;'>\n");
        html.append("<p>🎥 Evidencia Visual generada por SauceDemo Automation Framework</p>\n");
        html.append("<p>💡 Haz clic en cualquier imagen para verla en tamaño completo</p>\n");
        html.append("</div>\n");
        
        html.append("</div>\n</body>\n</html>");
        
        // Crear archivo de información adicional
        createTestInfo(duration);
        
        // Escribir HTML
        Files.write(Paths.get(videoPath), html.toString().getBytes());
        
        return videoPath;
    }
    
    private void createTestInfo(long duration) throws IOException {
        String infoPath = currentSessionDir + "/test_info.json";
        
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"testName\": \"").append(currentTestName).append("\",\n");
        json.append("  \"timestamp\": \"").append(LocalDateTime.now()).append("\",\n");
        json.append("  \"duration\": ").append(duration).append(",\n");
        json.append("  \"screenshotCount\": ").append(screenshots.size()).append(",\n");
        json.append("  \"browser\": \"").append(System.getProperty("browser", "chrome")).append("\",\n");
        json.append("  \"headless\": ").append(System.getProperty("headless", "false")).append(",\n");
        json.append("  \"baseUrl\": \"").append(System.getProperty("baseUrl", "https://www.saucedemo.com")).append("\",\n");
        json.append("  \"javaVersion\": \"").append(System.getProperty("java.version")).append("\",\n");
        json.append("  \"os\": \"").append(System.getProperty("os.name")).append("\"\n");
        json.append("}\n");
        
        Files.write(Paths.get(infoPath), json.toString().getBytes());
    }
    
    public String organizeVideo(String videoPath, boolean testPassed) {
        if (videoPath == null || !Files.exists(Paths.get(videoPath))) {
            return null;
        }
        
        try {
            // Mover todo el directorio de la sesión
            String sessionDir = Paths.get(videoPath).getParent().toString();
            String sessionName = Paths.get(sessionDir).getFileName().toString();
            
            String targetDir = testPassed ? VIDEO_DIR + "passed/" : VIDEO_DIR + "failed/";
            String newSessionDir = targetDir + sessionName;
            
            // Crear directorio destino
            Files.createDirectories(Paths.get(targetDir));
            
            // Mover directorio completo
            Files.move(Paths.get(sessionDir), Paths.get(newSessionDir));
            
            String newVideoPath = newSessionDir + "/video_evidence.html";
            
            String status = testPassed ? "exitoso" : "fallido";
            System.out.println("📁 Evidencia visual de test " + status + " guardada: " + newVideoPath);
            
            cleanupOldVideos();
            return newVideoPath;
            
        } catch (Exception e) {
            System.err.println("❌ Error organizando evidencia visual: " + e.getMessage());
            return videoPath;
        }
    }
    
    private void cleanupOldVideos() {
        if (maxVideosToKeep <= 0) return;
        
        try {
            cleanupDirectory(VIDEO_DIR + "passed/");
            cleanupDirectory(VIDEO_DIR + "failed/", maxVideosToKeep * 2);
        } catch (Exception e) {
            System.err.println("❌ Error en limpieza automática: " + e.getMessage());
        }
    }
    
    private void cleanupDirectory(String directory) {
        cleanupDirectory(directory, maxVideosToKeep);
    }
    
    private void cleanupDirectory(String directory, int maxDirs) {
        try {
            File dir = new File(directory);
            if (!dir.exists()) return;
            
            File[] dirs = dir.listFiles(File::isDirectory);
            if (dirs == null || dirs.length <= maxDirs) return;
            
            java.util.Arrays.sort(dirs, 
                java.util.Comparator.comparingLong(File::lastModified));
            
            int dirsToDelete = dirs.length - maxDirs;
            for (int i = 0; i < dirsToDelete; i++) {
                deleteDirectory(dirs[i]);
                System.out.println("🧹 Evidencia antigua eliminada: " + dirs[i].getName());
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error limpiando directorio " + directory + ": " + e.getMessage());
        }
    }
    
    private void deleteDirectory(File directory) {
        if (directory.exists()) {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        deleteDirectory(file);
                    } else {
                        file.delete();
                    }
                }
            }
            directory.delete();
        }
    }
    
    // Getters y métodos de utilidad
    public boolean isRecordingEnabled() {
        return recordingEnabled;
    }
    
    public void printConfiguration() {
        System.out.println("\n🎥 CONFIGURACIÓN DE EVIDENCIA VISUAL:");
        System.out.println("=====================================");
        System.out.println("Evidencia Habilitada: " + recordingEnabled);
        System.out.println("Método: Screenshots + HTML");
        System.out.println("Siempre Mantener: " + alwaysKeepVideos);
        System.out.println("Máximo Evidencias: " + maxVideosToKeep);
        System.out.println("Directorio: " + VIDEO_DIR);
        System.out.println("=====================================\n");
    }
    
    public void printVideoStatistics() {
        try {
            File passedDir = new File(VIDEO_DIR + "passed/");
            File failedDir = new File(VIDEO_DIR + "failed/");
            
            int passedCount = passedDir.exists() ? passedDir.list().length : 0;
            int failedCount = failedDir.exists() ? failedDir.list().length : 0;
            
            System.out.println("\n📊 ESTADÍSTICAS DE EVIDENCIA VISUAL:");
            System.out.println("=====================================");
            System.out.println("Evidencias de tests exitosos: " + passedCount);
            System.out.println("Evidencias de tests fallidos: " + failedCount);
            System.out.println("Total evidencias: " + (passedCount + failedCount));
            System.out.println("Tipo: Screenshots + HTML");
            System.out.println("=====================================\n");
            
        } catch (Exception e) {
            System.err.println("❌ Error obteniendo estadísticas: " + e.getMessage());
        }
    }
}