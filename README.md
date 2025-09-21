# 🚀 SauceDemo Automation Framework

> **Framework de automatización robusto con Selenium + Cucumber + Java + Maven para testing E2E con reportes Allure avanzados**

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://openjdk.java.net/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![Selenium](https://img.shields.io/badge/Selenium-4.15.0-green.svg)](https://selenium.dev/)
[![Cucumber](https://img.shields.io/badge/Cucumber-7.14.0-brightgreen.svg)](https://cucumber.io/)
[![Allure](https://img.shields.io/badge/Allure-2.25.0-yellow.svg)](https://allurereport.org/)

---

## 📖 Descripción

Framework completo de automatización para [SauceDemo](https://www.saucedemo.com/) que implementa el patrón **Page Object Model** con **TestContext**, reportes **Allure** integrados, captura automática de evidencia visual y validación de bugs conocidos de la aplicación.

### ✨ Características Principales

- 🎯 **Arquitectura Robusta**: Page Object Model + TestContext para escalabilidad
- 📊 **Reportes Avanzados**: Integración completa con Allure Framework
- 🔍 **Evidencia Visual**: Screenshots automáticos en fallos + grabación opcional
- 🐛 **Validación de Bugs**: Tests diseñados para problemas conocidos de SauceDemo
- 👥 **Multi-Usuario**: Suites específicas para cada tipo de usuario
- 🏷️ **Categorización**: Clasificación automática de fallos por tipo
- ⚡ **Ejecución Flexible**: Filtrado granular por tags

---

## 🏗️ Stack Tecnológico

- **Lenguaje**: Java 11+
- **Build Tool**: Maven 3.6+
- **Testing Framework**: JUnit 5 + Cucumber
- **Web Automation**: Selenium WebDriver 4.15.0
- **Reporting**: Allure Framework 2.25.0
- **Driver Management**: WebDriverManager (automático)
- **Patrón de Diseño**: Page Object Model + TestContext

---

## 🎭 Usuarios de SauceDemo Soportados

| Usuario | Credenciales | Comportamiento | Estado Esperado |
|---------|--------------|----------------|-----------------|
| **🟢 Standard User** | `standard_user` / `secret_sauce` | Funcionalidad completa | ✅ Debe pasar |
| **🔒 Locked Out User** | `locked_out_user` / `secret_sauce` | Usuario bloqueado | ✅ Debe fallar (seguridad) |
| **🐛 Problem User** | `problem_user` / `secret_sauce` | Múltiples bugs conocidos | ⚠️ Puede fallar (esperado) |
| **⏱️ Performance User** | `performance_glitch_user` / `secret_sauce` | Respuestas lentas | ⚠️ Puede fallar (performance) |
| **❌ Error User** | `error_user` / `secret_sauce` | Errores en formularios | ⚠️ Puede fallar (esperado) |
| **🎨 Visual User** | `visual_user` / `secret_sauce` | Problemas visuales | ⚠️ Puede fallar (UI issues) |

---

## 📁 Estructura del Proyecto

```
saucedemo-automation-framework/
├── 📁 src/test/
│   ├── 📁 java/
│   │   ├── 📁 pages/                 # Page Object Classes
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── InventoryPage.java
│   │   │   ├── CartPage.java
│   │   │   └── Checkout*.java
│   │   ├── 📁 stepdefinitions/       # Cucumber Step Definitions
│   │   │   ├── LoginSteps.java
│   │   │   ├── InventorySteps.java
│   │   │   ├── CartSteps.java
│   │   │   ├── CheckoutSteps.java
│   │   │   ├── CommonSteps.java
│   │   │   └── Hooks.java            # Before/After hooks
│   │   ├── 📁 utils/                 # Helper Classes
│   │   │   ├── TestContext.java      # Shared test context
│   │   │   ├── ScreenshotHelper.java # Screenshot utilities
│   │   │   ├── VideoRecordingHelper.java # Video recording
│   │   │   └── TestData.java         # Test data constants
│   │   └── 📁 runners/
│   │       └── TestRunner.java       # JUnit Platform Suite
│   └── 📁 resources/
│       ├── 📁 features/              # Cucumber Feature Files
│       │   ├── login.feature
│       │   ├── standard_user.feature
│       │   ├── problem_user.feature
│       │   ├── performance_glitch_user.feature
│       │   ├── visual_user.feature
│       │   ├── error_user.feature
│       │   └── locked_out_user.feature
│       ├── allure.properties         # Allure configuration
│       ├── categories.json           # Failure categorization
│       ├── junit-platform.properties # JUnit Platform config
│       └── environment.properties    # Environment info
├── 📁 target/                        # Build output
│   ├── 📁 allure-results/           # Allure raw data
│   └── 📁 allure-report/            # Generated HTML report
├── 📁 reports/                       # Test evidence
│   ├── 📁 screenshots/              # Screenshot files
│   └── 📁 videos/                   # Video recordings
│       ├── 📁 passed/               # Successful test videos
│       └── 📁 failed/               # Failed test videos
├── pom.xml                          # Maven configuration
├── .gitignore
└── README.md
```

---

## 🚀 Instalación y Configuración

### Prerrequisitos

```bash
# Verificar instalaciones requeridas
java -version    # Java 11+
mvn -version    # Maven 3.6+
```

### Instalación

```bash
# 1. Clonar el repositorio
git clone https://github.com/tu-usuario/saucedemo-automation-framework.git
cd saucedemo-automation-framework

# 2. Instalar dependencias
mvn clean install

# 3. Verificar instalación
mvn test -Dcucumber.filter.tags="@smoke"
```

---

## 🧪 Ejecución de Pruebas

### Comandos Básicos

```bash
# Ejecutar todas las pruebas
mvn clean test

# Ejecutar con reporte Allure inmediato
mvn clean test allure:serve

# Solo generar reporte Allure
mvn allure:report
```

### Ejecución por Tags

```bash
# Pruebas críticas (smoke)
mvn test -Dcucumber.filter.tags="@smoke"

# Usuario específico
mvn test -Dcucumber.filter.tags="@standard-user-dedicated"

# Pruebas de bugs conocidos
mvn test -Dcucumber.filter.tags="@bug"

# Pruebas end-to-end
mvn test -Dcucumber.filter.tags="@e2e"

# Pruebas de performance
mvn test -Dcucumber.filter.tags="@performance"
```

### Ejecución con Grabación de Video

```bash
# Habilitar grabación de video
mvn test -Dvideo.recording.enabled=true

# Video + reporte inmediato
mvn test -Dvideo.recording.enabled=true allure:serve

# Video solo para pruebas específicas
mvn test -Dcucumber.filter.tags="@problem-user" -Dvideo.recording.enabled=true
```

### Configuración de Navegador

```bash
# Chrome (por defecto)
mvn test

# Firefox
mvn test -Dbrowser=firefox

# Modo headless
mvn test -Dheadless=true

# Combinaciones
mvn test -Dbrowser=firefox -Dheadless=true -Dvideo.recording.enabled=true
```

---

## 📊 Sistema de Reportes

### Reportes Allure (Principal)

```bash
# Generar y abrir reporte en navegador
mvn allure:serve

# Solo generar HTML (sin abrir navegador)
mvn allure:report
# Ver en: target/allure-report/index.html
```

**Características del Reporte Allure:**
- 📊 Dashboard con métricas y gráficos
- 🏷️ Categorización automática de fallos
- 📸 Screenshots adjuntos automáticamente
- 🎥 Videos de evidencia (cuando está habilitado)
- ⏱️ Métricas de tiempo de ejecución
- 📈 Tendencias históricas
- 🔍 Filtrado avanzado por Epic/Feature/Story

### Reportes Adicionales

```bash
# Reporte HTML de Cucumber
# Ubicación: target/cucumber-html-report.html

# Resultados JSON para CI/CD
# Ubicación: target/cucumber.json

# Resultados XML JUnit
# Ubicación: target/cucumber.xml
```

### Evidencia Visual

```bash
# Screenshots automáticos en fallos
# Ubicación: reports/screenshots/

# Videos organizados por resultado
# Ubicación: reports/videos/passed/ y reports/videos/failed/
```

---

## 🏷️ Sistema de Tags

### Tags de Usuario
```bash
@standard-user-dedicated     # Pruebas específicas para standard_user
@problem-user-dedicated      # Pruebas para problem_user con bugs
@performance-glitch-user-dedicated  # Pruebas de performance
@visual-user-dedicated       # Pruebas de problemas visuales
@error-user-dedicated        # Pruebas de errores conocidos
@locked-out-user-dedicated   # Pruebas de seguridad
```

### Tags de Tipo de Prueba
```bash
@smoke                       # Pruebas críticas básicas
@e2e                        # Pruebas end-to-end completas
@happy-path                 # Flujos principales exitosos
@negative                   # Pruebas de casos negativos
@bug                        # Validación de bugs conocidos
@performance                # Pruebas de rendimiento
@visual                     # Pruebas de problemas visuales
```

### Tags de Funcionalidad
```bash
@login-saucedemo            # Funcionalidad de login
@inventory                  # Gestión de inventario
@cart-management            # Operaciones del carrito
@checkout-validations       # Validaciones del checkout
@sorting                    # Ordenamiento de productos
```

---

## 🐛 Bugs Conocidos y Fallos Esperados

Este framework incluye **intencionalmente** pruebas que pueden fallar para validar bugs conocidos:

### Problem User
- 🖼️ Todas las imágenes de productos son idénticas
- 🛒 Solo 3 productos (posiciones 1, 2, 5) pueden agregarse al carrito
- ❌ Botones "Remove" no funcionan desde inventario
- 🔄 Bug en campo "Last Name" del checkout

### Performance Glitch User
- ⏱️ Login toma más de 2 segundos
- 🐌 Navegación notablemente lenta
- 📊 Todas las acciones tienen retrasos medibles

### Visual User
- 🔄 Ordenamiento de productos no funciona
- 🐕 Primera imagen nunca cambia (perro persistente)
- ✅ Funcionalidad básica sigue operativa

### Error User
- ❌ Dropdown de ordenamiento genera errores
- 🔄 Campo "Last Name" redirige a "First Name"

### Locked Out User
- 🔒 No puede hacer login (comportamiento de seguridad esperado)

---

## 🔧 Configuración Avanzada

### Variables de Sistema

```bash
# Configuración de navegador
-Dbrowser=chrome|firefox|edge
-Dheadless=true|false

# Configuración de video
-Dvideo.recording.enabled=true|false
-Dvideo.always.keep=true|false
-Dvideo.max.keep=50

# Configuración de pruebas
-DbaseUrl=https://custom-url.com
-Dcucumber.filter.tags="@tag1 and @tag2"
```

### Archivos de Configuración

```properties
# allure.properties - Configuración de Allure
allure.results.directory=target/allure-results
allure.project.name=SauceDemo Automation Framework

# junit-platform.properties - Configuración de JUnit
cucumber.junit-platform.naming-strategy=long
cucumber.publish.enabled=false
```

---

## 🚨 Troubleshooting

### Problemas Comunes

**1. Error de ChromeDriver:**
```bash
# WebDriverManager maneja esto automáticamente
# Si persiste, verificar versión de Chrome
```

**2. Fallos en Allure:**
```bash
# Limpiar y regenerar
mvn clean
mvn test
mvn allure:report
```

**3. Screenshots fallan:**
```bash
# Verificar permisos del directorio reports/
mkdir -p reports/screenshots
chmod 755 reports/
```

**4. Tests no se ejecutan:**
```bash
# Verificar sintaxis de tags
mvn test -Dcucumber.filter.tags="@smoke" -X
```

---

## 📈 Mejores Prácticas

### Para Desarrollo
1. **Usar Page Object Model** consistentemente
2. **Agregar screenshots** en fallos críticos
3. **Implementar waits explícitos** en lugar de Thread.sleep
4. **Mantener TestData** centralizado
5. **Usar tags descriptivos** para organización

### Para Ejecución
1. **Ejecutar smoke tests** antes de suites completas
2. **Usar video recording** para debugging complejo
3. **Revisar reportes Allure** para análisis de tendencias
4. **Filtrar por tags** para ejecución eficiente
5. **Mantener evidencia** de fallos importantes

### Para CI/CD
```bash
# Comando para CI/CD
mvn clean test -Dheadless=true -Dcucumber.filter.tags="@smoke" allure:report
```

---

## 🤝 Contribuir

1. Fork del repositorio
2. Crear rama feature (`git checkout -b feature/nueva-funcionalidad`)
3. Implementar cambios con tests
4. Verificar que reportes Allure funcionan
5. Commit (`git commit -am 'Agregar nueva funcionalidad'`)
6. Push (`git push origin feature/nueva-funcionalidad`)
7. Crear Pull Request

---

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver [LICENSE](LICENSE) para detalles.

---

## 🔗 Enlaces Útiles

- [SauceDemo App](https://www.saucedemo.com/) - Aplicación bajo prueba
- [Allure Framework](https://allurereport.org/) - Documentación de reportes
- [Cucumber Docs](https://cucumber.io/docs/cucumber/) - Documentación BDD
- [Selenium WebDriver](https://www.selenium.dev/documentation/) - Documentación WebDriver
- [Maven Guide](https://maven.apache.org/guides/) - Guías de Maven

---

**Estado del Framework**: ✅ Listo para Producción | 📊 Reportes Allure | 🎯 85+ Escenarios | 👥 6 Tipos de Usuario
