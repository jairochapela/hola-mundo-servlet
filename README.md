# Hola Mundo Servlet

Proyecto introductorio al mundo de los servlets utilizando Jakarta EE, Maven y Jetty.

## Descripción

Este proyecto es una aplicación web simple que demuestra los conceptos básicos de los servlets en Java utilizando Jakarta EE. El servidor embebido Jetty se utiliza para ejecutar y probar la aplicación. Se trata de un "Hola Mundo" básico que responde a las solicitudes HTTP con un mensaje simple.

## Tecnologías

- **Java** (JDK 17 o superior)
- **Jakarta EE** (Servlet API)
- **Maven** - Gestión de dependencias y construcción
- **Jetty** - Servidor web embebido

## Requisitos

- JDK 17 o superior (probado con JDK 23)
- Maven 3.6 o superior

## Estructura del Proyecto

```
hola-mundo-servlet/
├── src/
│   └── main/
│       ├── java/
│       └── webapp/
├── pom.xml
└── README.md
```

## Instalación

1. Clonar el repositorio
2. Navegar al directorio del proyecto

```bash
cd hola-mundo-servlet
```

## Compilar y Ejecutar

```bash
# Compilar el proyecto
mvn compile

# Ejecutar con Jetty
mvn jetty:run
```

La aplicación estará disponible en `http://localhost:8080/holamundo/`.

## Uso

Accede a `http://localhost:8080/holamundo/holamundo` en tu navegador para ver el servlet en acción.

## Autor

Jairo Chapela

## Licencia

Este proyecto es de código abierto y está disponible para fines educativos.