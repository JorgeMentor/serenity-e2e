# 🧪 Prueba E2E – Compra en Demoblaze (Serenity BDD + Screenplay)

## 📌 Descripción
Este proyecto contiene una prueba funcional automatizada **End to End (E2E)** del flujo de compra en la página:

👉 https://www.demoblaze.com/

La automatización fue desarrollada utilizando **Serenity BDD**, **Cucumber** y el **Screenplay Pattern**, siguiendo buenas prácticas de automatización y diseño orientado al negocio.

---

## 🎯 Alcance de la prueba
El flujo automatizado cubre los siguientes pasos:

- Apertura de la página Demoblaze  
- Agregar **dos productos** al carrito  
- **Visualizar el carrito**  
- Completar el formulario de compra  
- Finalizar la compra exitosamente  

La prueba contempla dos tipos de ejecución:
- Datos **hardcodeados** (flujo base E2E)
- Datos **parametrizados desde archivo CSV**

---

## 🛠️ Tecnologías utilizadas
- Java 17  
- Maven  
- Serenity BDD 5.x  
- Cucumber  
- Selenium WebDriver  
- Screenplay Pattern  
- Navegador Google Chrome  

---

## 📁 Estructura del proyecto
src
└── test
├── java
│ └── com.jorgito.qa
│ ├── model -> Modelos de datos (Buyer)
│ ├── tasks -> Tareas Screenplay
│ ├── ui -> Page Objects / Targets
│ ├── steps -> Step Definitions
│ └── RunCucumberTest.java
└── resources
├── features -> Archivos .feature
├── data -> Datos de prueba (buyers.csv)
└── serenity.conf


---

## ▶️ Ejecución de las pruebas
Desde la raíz del proyecto ejecutar:

```bash
mvn clean verify

Este comando:
Limpia ejecuciones anteriores
Ejecuta los escenarios automatizados
Genera los reportes de Serenity

📊 Reportes

Los reportes se generan automáticamente en la siguiente ruta: target/site/serenity/index.html
Abrir el archivo index.html en el navegador para visualizar los resultados.

👤 Autor

Ejercicio desarrollado por Jorge Escobar
Perfil QA Automation / QA Engineer