# QA Lab Web - Automatización de Tienda en Línea

## 📝 Descripción

Proyecto de automatización de pruebas de regresión para la tienda en línea [QALab Store](https://qalab.bensg.com/store). Este framework permite detectar defectos críticos en:

- ✅ Disponibilidad de la página principal
- ✅ Servicio de autenticación
- ✅ Conexión con la BD (listado de productos)
- ✅ Cálculo de precios en el carrito

## 🎯 Objetivo

Ejecutar pruebas automatizadas diariamente a las 5:00 AM para identificar problemas de forma temprana y notificar al equipo de mantenimiento.

## 🛠️ Tecnologías

- **Java** 24
- **Selenium WebDriver** 4.5.0
- **Cucumber BDD** (Gherkin en español)
- **JUnit** / **Maven**
- **Page Object Model (POM)**

## 📂 Estructura del Proyecto

```
src/test/
├── java/com/nttdata/
│   ├── core/               # DriverManager
│   ├── page/               # Page Objects
│   ├── steps/              # Lógica de interacción
│   ├── stepsdefinitions/   # Definiciones Cucumber
│   └── runner/             # Configuración de ejecución
└── resources/features/
    └── MyStore.feature     # Escenarios en Gherkin
```

## 🚀 Ejecución

```bash
# Ejecutar todas las pruebas
mvn clean test

# Ver reporte HTML
target/cucumber/cucumber-report.html
```

## 📋 Flujo de Validación

```gherkin
Escenario: Validación del precio de un producto
  Dado estoy en la página de la tienda
  Y me logueo con mi usuario y clave
  Cuando navego a la categoria y subcategoria
  Y agrego unidades del primer producto al carrito
  Entonces valido en el popup la confirmación del producto agregado
  Y valido en el popup que el monto total sea calculado correctamente
  Cuando finalizo la compra
  Entonces valido el titulo de la pagina del carrito
  Y vuelvo a validar el calculo de precios en el carrito
```

## 📊 Reportes

Los reportes se generan en formato **HTML** en la carpeta `target/cucumber/`. El automatizador revisa estos reportes diariamente para comunicar al equipo de mantenimiento cualquier problema detectado.

