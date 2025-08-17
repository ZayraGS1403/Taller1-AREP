# HTTP Server - Java Implementation

Un servidor HTTP simple implementado en Java que puede servir archivos estáticos, manejar formularios GET/POST y proporcionar servicios web básicos.
El servidor fue programado para leer archivos del sistema local y responder con diversos tipos de recursos, incluyendo páginas HTML, estilo CSS, archivos JavaScript e imágenes.

### Prerequisites

Para instalar y ejecutar este software necesitas:

- **Java 21** o superior
- **Apache Maven 3.6+** para la gestión de dependencias y construcción del proyecto
- **Git** para clonar el repositorio

#### Instalación de Java 21
```bash
# Verifica si tienes Java instalado
java -version

# Si no tienes Java 21, descárgalo desde:
# https://adoptium.net/ o https://www.oracle.com/java/technologies/downloads/
```

#### Instalación de Maven
```bash
# Verifica si tienes Maven instalado
mvn -version

# Si no tienes Maven, descárgalo desde:
# https://maven.apache.org/download.cgi
```

## Installing

Sigue estos pasos para configurar el entorno de desarrollo:

### Paso 1: Clonar el repositorio
```bash
git clone https://github.com/ZayraGS1403/httpserver.git
cd httpserver
```

### Paso 2: Compilar el proyecto
```bash
mvn clean compile
```

### Paso 3: Ejecutar el servidor
```bash
mvn clean compile exec:java
```

El servidor se iniciará en el puerto 35000. Podrás acceder a él desde tu navegador en `http://localhost:35000`

### Paso 4: Verificar la instalación

Abre tu navegador web y navega a:
- `http://localhost:35000` - Página principal con formularios de ejemplo
- `http://localhost:35000/index.html` - Página de inicio
- `http://localhost:35000/pajaro.jpg` - Imagen de ejemplo
- `http://localhost:35000/jiraga.png` - Otra imagen de ejemplo

## Running the tests

Para ejecutar las pruebas automatizadas del sistema:

```bash
mvn test
```


## Built With

* **Java 21** - Lenguaje de programación principal
* [Maven](https://maven.apache.org/) - Gestión de dependencias y construcción
* [JUnit 5](https://junit.org/junit5/) - Framework de pruebas unitarias


## Características principales

- **Servidor HTTP básico**: Implementación desde cero usando sockets Java
- **Servicio de archivos estáticos**: HTML, CSS, JavaScript, imágenes
- **Manejo de formularios**: Soporte para métodos GET y POST
- **Múltiples tipos MIME**: Detección automática del tipo de contenido
- **Arquitectura modular**: Separación de responsabilidades en diferentes clases

## Estructura del proyecto

```
httpserver/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/mycompany/httpserver/
│   │   │       ├── HttpServer.java      # Servidor principal
│   │   │       ├── URLParser.java       # Parser de URLs ejercio en clase
│   │   │       ├── URLReader.java       # Lector de recursos ejercio en clase
│   │   │       ├── EchoServer.java      # Servidor echo de ejemplo ejercio en clase
│   │   │       └── EchoClient.java      # Cliente echo de ejemplo ejercio en clase
│   │   └── resorces/                    # Archivos estáticos
│   │       ├── index.html
│   │       ├── styles/style.css
│   │       ├── scripts/script.js
│   │       └── images/
│   └── test/
│       └── java/                        
├── pom.xml                              
└── README.md
```


## Authors

* **Zayra Gutierrez** - *Trabajo inicial* - [ZayraGS1403](https://github.com/ZayraGS1403)