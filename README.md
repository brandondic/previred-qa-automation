# Previred Automation Framework

Proyecto de automatización robusto diseñado para validar flujos críticos de negocio en el portal de Previred, utilizando Java, Selenium WebDriver y TestNG.

Este proyecto implementa el patrón de diseño **Page Object Model (POM)** y estrategias de **Data-Driven Testing** para garantizar una ejecución eficiente y mantenible.

📋 Descripción del Problema
La plataforma de Previred maneja flujos complejos que involucran múltiples perfiles (Afiliados, Administrativos, Médicos), validaciones de reglas de negocio y estados de solicitudes. La automatización resuelve la necesidad de realizar pruebas de regresión exhaustivas en procesos como:

*   **Flujo SAGCOM**: Desde el ingreso de la solicitud hasta la asignación de médicos y gestión de citas.
*   **Enfermo Terminal**: Validación de solicitudes específicas para casos de enfermedad terminal.

Dificultad principal: El manejo dinámico de estados, la interacción con múltiples perfiles de usuario y la gestión de grandes volúmenes de datos de prueba.

🗂️ Implementaciones y Flujos
El proyecto se organiza en capas para separar la lógica de negocio de los localizadores y utilitarios.

1. Flujo SAGCOM (Camino Feliz)
Implementa la secuencia completa del proceso SAGCOM, dividida en etapas lógicas:
*   **Pasos 1-6**: Ingreso y creación de la solicitud.
*   **Pasos 7-8**: Análisis de admisibilidad por perfil administrativo.
*   **Pasos 9-10**: Asignación de médicos especialistas.
*   **Pasos 11-13**: Gestión, confirmación y asistencia a citas médicas.

¿Cómo funciona?
Se utiliza un proveedor de datos (`@DataProvider`) que lee parámetros desde archivos CSV, permitiendo ejecutar el mismo flujo con múltiples casos de prueba sin cambiar el código.

2. Gestión de Enfermo Terminal
Automatización de los flujos de validación para solicitudes de beneficios por enfermedad terminal, asegurando que los localizadores específicos y las reglas de negocio se cumplan.

🛠️ Tecnologías y Arquitectura
El proyecto utiliza una estructura de **Page Object Model (POM)**:

Componente | Descripción
--- | ---
**Page Objects** | Repositorio central de localizadores (By, Xpath, ID) para cada página.
**Page Events** | Métodos funcionales que representan acciones del usuario (login, llenar formularios).
**Utils** | Herramientas para manejo de CSV, captura de eventos, esperas explícitas y reportes.
**Tests** | Clases de TestNG que orquestan la ejecución de los flujos.

🔍 Características Destacadas
*   **Data-Driven**: Integración con `OpenCSV` para parametrización externa.
*   **Robustez**: Uso de `WebDriverWait` y utilitarios de fetching para evitar fallos por sincronización.
*   **Reporting**: Logs detallados de cada caso de prueba mediante `GG_Utils`.
*   **Mantenibilidad**: Separación clara entre localizadores (`pageObjects`) y lógica (`pageEvents`).

⏱️ Complejidad y Escalabilidad
*   **Escalabilidad**: Fácil adición de nuevos flujos creando nuevos `pageObjects` y `pageEvents`.
*   **Eficiencia**: Ejecución paralela opcional a través de `testng.xml`.

🚀 Cómo ejecutar
1. Asegúrate de tener configurado el JDK 11+ y Maven.
2. Actualiza los drivers de navegador si es necesario.
3. Ejecuta los tests desde la terminal:

```bash
# Ejecutar todos los flujos definidos en testng.xml
mvn test -DsuiteXmlFile=testng.xml

# O ejecutar una clase específica
mvn test -Dtest=CU001_Camino_Feliz_Flujo_Sagcom
```

📁 Estructura del Proyecto
```text
Previred/
├── src/
│   ├── main/java/
│   │   ├── pageObjects/     # Localizadores (Sagcom, Enfermo Terminal)
│   │   ├── pageEvents/      # Lógica funcional y pasos de negocio
│   │   └── utils/           # Manejo de CSV, WebDriver, Eventos, Validaciones
│   ├── resource/java/       # BaseTest y configuración de driver
│   └── test/java/previred/  # Casos de prueba (CU0008, CC_Test)
├── CC_Logs_2p/              # Reportes, logs y evidencias (Ignorado en git)
├── pom.xml                  # Dependencias de Maven
├── testng.xml               # Configuración de suites de prueba
└── .gitignore               # Exclusiones de Git
```
