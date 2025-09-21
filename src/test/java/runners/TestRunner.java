package runners;

import org.junit.platform.suite.api.*;
import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, " +
        "html:target/cucumber-html-report.html, " +
        "json:target/cucumber.json, " +
        "junit:target/cucumber.xml, " +
        "timeline:target/timeline, " +
        "rerun:target/rerun.txt, " +
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepdefinitions")
@ConfigurationParameter(key = FEATURES_PROPERTY_NAME, value = "src/test/resources/features")
// @ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "")
@ConfigurationParameter(key = EXECUTION_DRY_RUN_PROPERTY_NAME, value = "false")
@ConfigurationParameter(key = PLUGIN_PUBLISH_ENABLED_PROPERTY_NAME, value = "false")
@ConfigurationParameter(key = PLUGIN_PUBLISH_QUIET_PROPERTY_NAME, value = "true")
@ConfigurationParameter(key = SNIPPET_TYPE_PROPERTY_NAME, value = "camelcase")
@ConfigurationParameter(key = OBJECT_FACTORY_PROPERTY_NAME, value = "io.cucumber.picocontainer.PicoFactory")
public class TestRunner {
    // Esta clase permanece vacía
    // Solo sirve como punto de entrada para ejecutar las pruebas
    
    /*
     * INTEGRACIÓN ALLURE CONFIGURADA:
     * ================================
     * 
     * Plugin Allure agregado: io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm
     * 
     * Configuraciones en pom.xml:
     * - AspectJ para @Step y @Attachment
     * - Allure dependencies (allure-cucumber7-jvm, allure-junit5)
     * - Plugin Maven para generar reportes
     * 
     * Archivos de configuración:
     * - allure.properties (configuración básica)
     * - categories.json (categorización de fallos)
     * - environment.properties (información del entorno)
     * 
     * COMANDOS PARA ALLURE:
     * ====================
     * 
     * 1. Ejecutar tests y generar resultados:
     *    mvn clean test
     * 
     * 2. Generar reporte Allure:
     *    mvn allure:report
     * 
     * 3. Servir reporte en navegador:
     *    mvn allure:serve
     * 
     * 4. Con video recording:
     *    mvn test -Dvideo.recording.enabled=true -Dvideo.always.keep=true
     * 
     * 5. Con diferentes usuarios:
     *    mvn test -Dcucumber.filter.tags="@standard-user-dedicated"
     *    mvn test -Dcucumber.filter.tags="@problem-user-dedicated"
     *    mvn test -Dcucumber.filter.tags="@performance-glitch-user-dedicated"
     * 
     * TAGS DISPONIBLES CON ANOTACIONES ALLURE:
     * ========================================
     * 
     * Features (Epic/Feature):
     * @login-saucedemo     - Epic: Authentication, Feature: Login Process
     * @inventory           - Epic: Product Management, Feature: Inventory
     * @e2e                 - Epic: End-to-End Testing, Feature: Complete Workflows
     * @purchase            - Epic: E-Commerce, Feature: Purchase Process
     * 
     * Usuarios (Epic/Feature/Story):
     * @standard-user              - Epic: User Testing, Feature: Standard User
     * @locked-out-user            - Epic: Security Testing, Feature: Locked User
     * @problem-user               - Epic: Bug Validation, Feature: Problem User
     * @performance-glitch-user    - Epic: Performance Testing, Feature: Performance Issues
     * @error-user                 - Epic: Error Testing, Feature: Error User
     * @visual-user               - Epic: Visual Testing, Feature: Visual Issues
     * 
     * Tipos de test (Severity/Labels):
     * @smoke           - Severity: BLOCKER, Epic: Smoke Testing
     * @happy-path      - Severity: CRITICAL, Label: positive
     * @negative        - Severity: NORMAL, Label: negative  
     * @bug             - Severity: MINOR, Label: known_issue
     * @performance     - Epic: Performance Testing
     * @visual          - Epic: Visual Testing
     * @sorting         - Feature: Product Sorting
     * @add-to-cart     - Feature: Cart Management
     * @checkout-bug    - Feature: Checkout Process, Label: bug
     * @cart-management - Feature: Cart Operations
     * @checkout-validations - Feature: Checkout Validations
     * 
     * EJEMPLOS DE EJECUCIÓN CON ALLURE:
     * =================================
     * 
     * # Tests básicos con reporte
     * mvn clean test allure:report allure:serve
     * 
     * # Solo smoke tests
     * mvn test -Dcucumber.filter.tags="@smoke" allure:serve
     * 
     * # Tests de usuario estándar con video
     * mvn test -Dcucumber.filter.tags="@standard-user and @happy-path" \
     *          -Dvideo.recording.enabled=true
     * 
     * # Validación de bugs conocidos
     * mvn test -Dcucumber.filter.tags="@bug and not @visual" allure:report
     * 
     * # Tests de performance con reporte detallado
     * mvn test -Dcucumber.filter.tags="@performance" \
     *          -Dvideo.recording.enabled=true \
     *          allure:report
     * 
     * # Ejecución completa con archivos de video organizados
     * mvn test -Dvideo.recording.enabled=true \
     *          -Dvideo.always.keep=true \
     *          -Dvideo.max.keep=100 \
     *          allure:serve
     * 
     * ESTRUCTURA DE REPORTES ALLURE:
     * ==============================
     * 
     * target/allure-results/     - Resultados raw de Allure
     * target/allure-report/      - Reporte HTML generado
     * reports/videos/passed/     - Videos de tests exitosos
     * reports/videos/failed/     - Videos de tests fallidos
     * reports/screenshots/       - Screenshots de debug
     * reports/logs/              - Logs de errores
     * 
     * CARACTERÍSTICAS ALLURE CONFIGURADAS:
     * ====================================
     * 
     * ✅ Categorización automática de fallos
     * ✅ Screenshots automáticos en fallos
     * ✅ Videos adjuntos a reportes
     * ✅ Información del entorno
     * ✅ Jerarquía Epic/Feature/Story
     * ✅ Severity levels
     * ✅ Known issues tracking
     * ✅ Performance measurements
     * ✅ Browser information
     * ✅ Test duration tracking
     * ✅ Attachment support
     * ✅ Timeline visualization
     * ✅ Trends analysis
     * ✅ Categories customization
     * 
     * CONFIGURACIÓN MAVEN PROFILES:
     * =============================
     * 
     * # Ejecutar con video
     * mvn test -Pvideo
     * 
     * # Ejecutar headless
     * mvn test -Pheadless
     * 
     * # Ejecutar en Firefox
     * mvn test -Pfirefox
     * 
     * # Para CI/CD
     * mvn test -Pci
     * 
     * # Con reporte automático
     * mvn test -Pallure-report
     * 
     * VARIABLES DE SISTEMA DISPONIBLES:
     * =================================
     * 
     * -Dbrowser=chrome|firefox|edge
     * -Dheadless=true|false
     * -DbaseUrl=https://custom-url.com
     * -Dvideo.recording.enabled=true|false
     * -Dvideo.always.keep=true|false
     * -Dvideo.max.keep=50
     * -Dcucumber.filter.tags="@tag1 and @tag2"
     * -Dallure.results.directory=custom/path
     */
}