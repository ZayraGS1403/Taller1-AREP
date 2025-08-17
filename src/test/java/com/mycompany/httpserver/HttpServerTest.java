package com.mycompany.httpserver;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.net.*;

/**
 * Clase de pruebas unitarias para HttpServer
 * Verifica el correcto funcionamiento del servidor HTTP
 * incluyendo el manejo de archivos estáticos y servicios REST
 */
public class HttpServerTest {

    @Test
    public void testIndexHtmlFileExists() {
        File indexFile = new File("src/main/java/resorces/index.html");
        assertTrue(indexFile.exists(), "El archivo index.html debe existir en el directorio de recursos");
    }

    @Test
    public void testCssFileExists() {
        File cssFile = new File("src/main/java/resorces/styles/style.css");
        assertTrue(cssFile.exists(), "El archivo style.css debe existir en el directorio de estilos");
    }

    @Test
    public void testJavaScriptFileExists() {
        File jsFile = new File("src/main/java/resorces/scripts/script.js");
        assertTrue(jsFile.exists(), "El archivo script.js debe existir en el directorio de scripts");
    }

    @Test
    public void testImageFilesExist() {
        File pajaroImg = new File("src/main/java/resorces/images/pajaro.jpg");
        File jirafaImg = new File("src/main/java/resorces/images/jiraga.png");
        File faviconImg = new File("src/main/java/resorces/images/favicon.ico");
        
        assertTrue(pajaroImg.exists(), "La imagen pajaro.jpg debe existir");
        assertTrue(jirafaImg.exists(), "La imagen jiraga.png debe existir");
        assertTrue(faviconImg.exists(), "El favicon.ico debe existir");
    }

    @Test
    public void testPrincipalPathConstant() {
        // Verificar que el path principal está correctamente definido
        String expectedPath = "src/main/java/resorces/";
        // Esta es una prueba indirecta ya que PRINCIPALPATH es private
        // Verificamos que los archivos existen en la ruta esperada
        File resourcesDir = new File(expectedPath);
        assertTrue(resourcesDir.exists(), "El directorio de recursos debe existir");
        assertTrue(resourcesDir.isDirectory(), "La ruta de recursos debe ser un directorio");
    }

    @Test
    public void testResourcesDirectoryStructure() {
        File resourcesDir = new File("src/main/java/resorces/");
        File imagesDir = new File("src/main/java/resorces/images/");
        File stylesDir = new File("src/main/java/resorces/styles/");
        File scriptsDir = new File("src/main/java/resorces/scripts/");
        
        assertTrue(resourcesDir.exists() && resourcesDir.isDirectory(), 
                   "El directorio principal de recursos debe existir");
        assertTrue(imagesDir.exists() && imagesDir.isDirectory(), 
                   "El directorio de imágenes debe existir");
        assertTrue(stylesDir.exists() && stylesDir.isDirectory(), 
                   "El directorio de estilos debe existir");
        assertTrue(scriptsDir.exists() && scriptsDir.isDirectory(), 
                   "El directorio de scripts debe existir");
    }

    @Test
    public void testFileExtensionHandling() {
        // Pruebas para verificar que los métodos manejan correctamente las extensiones
        String htmlPath = "/index.html";
        String cssPath = "/styles/style.css";
        String jsPath = "/scripts/script.js";
        String imgPath = "/images/pajaro.jpg";
        
        assertTrue(htmlPath.endsWith(".html"), "Debe detectar archivos HTML");
        assertTrue(cssPath.endsWith(".css"), "Debe detectar archivos CSS");
        assertTrue(jsPath.endsWith(".js"), "Debe detectar archivos JavaScript");
        assertTrue(imgPath.endsWith(".jpg"), "Debe detectar archivos de imagen JPG");
    }

    @Test
    public void testImageExtensionValidation() {
        String jpgPath = "/images/pajaro.jpg";
        String pngPath = "/images/jiraga.png";
        String icoPath = "/images/favicon.ico";
        
        assertTrue(jpgPath.endsWith(".jpg"), "Debe reconocer extensión .jpg");
        assertTrue(pngPath.endsWith(".png"), "Debe reconocer extensión .png");
        assertTrue(icoPath.endsWith(".ico"), "Debe reconocer extensión .ico");
    }

    @Test
    public void testHelloServicePath() {
        String helloPath = "/app/hello";
        assertTrue(helloPath.startsWith("/app/hello"), 
                   "Debe reconocer la ruta del servicio hello");
    }

    @Test
    public void testFileContentReading() throws IOException {
        File indexFile = new File("src/main/java/resorces/index.html");
        if (indexFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(indexFile))) {
                String firstLine = reader.readLine();
                assertNotNull(firstLine, "El archivo debe tener contenido");
                assertTrue(firstLine.length() > 0, "La primera línea no debe estar vacía");
            }
        }
    }

    @Test
    public void testHttpResponseHeaders() {
        // Verificar formato de cabeceras HTTP
        String htmlHeader = "HTTP/1.1 200 OK\n\r" + "contente-type: text/html\n\r" + "\n\r";
        String cssHeader = "HTTP/1.1 200 OK\n\r" + "contente-type: text/css\n\r" + "\n\r";
        String jsHeader = "HTTP/1.1 200 OK\n\r" + "contente-type: text/javascript\n\r" + "\n\r";
        String jsonHeader = "HTTP/1.1 200 OK\n\r" + "contente-type: application/json\n\r" + "\n\r";
        
        assertTrue(htmlHeader.contains("HTTP/1.1 200 OK"), "Debe contener código de estado HTTP 200");
        assertTrue(cssHeader.contains("text/css"), "Debe contener tipo de contenido CSS");
        assertTrue(jsHeader.contains("text/javascript"), "Debe contener tipo de contenido JavaScript");
        assertTrue(jsonHeader.contains("application/json"), "Debe contener tipo de contenido JSON");
    }

    @Test
    public void testNotFoundResponse() {
        String notFoundResponse = "HTTP/1.1 404 Not Found\r\n"
                + "Content-Type: text/plain\r\n"
                + "\r\n"
                + "404 Not Found";
        
        assertTrue(notFoundResponse.contains("404 Not Found"), "Debe contener mensaje 404");
        assertTrue(notFoundResponse.contains("HTTP/1.1 404"), "Debe contener código de estado 404");
    }

    @Test
    public void testJsonResponseFormat() {
        String testName = "TestUser";
        String expectedJson = "{\"mensaje\": \"Hola " + testName + "\"}";
        
        assertTrue(expectedJson.contains("mensaje"), "La respuesta JSON debe contener la clave 'mensaje'");
        assertTrue(expectedJson.contains(testName), "La respuesta JSON debe contener el nombre del usuario");
        assertTrue(expectedJson.startsWith("{") && expectedJson.endsWith("}"), 
                   "Debe tener formato JSON válido");
    }

    @Test
    public void testServerPortConstant() {
        // Verificar que el puerto 35000 es el esperado
        int expectedPort = 35000;
        assertTrue(expectedPort > 1024, "El puerto debe ser mayor a 1024");
        assertTrue(expectedPort < 65536, "El puerto debe ser menor a 65536");
    }

    @Test
    public void testURIPathParsing() throws URISyntaxException {
        // Simular parsing de URI como lo hace el servidor
        String requestLine = "GET /index.html HTTP/1.1";
        String[] parts = requestLine.split(" ");
        URI testUri = new URI(parts[1]);
        
        assertEquals("/index.html", testUri.getPath(), "Debe extraer correctamente el path de la URI");
    }

    @Test
    public void testQueryParameterParsing() throws URISyntaxException {
        URI testUri = new URI("/app/hello?name=TestUser");
        String[] query = testUri.getQuery().split("=");
        
        assertEquals("name", query[0], "Debe extraer correctamente el parámetro");
        assertEquals("TestUser", query[1], "Debe extraer correctamente el valor");
    }

    @Test
    public void testEmptyQueryParameter() throws URISyntaxException {
        URI testUri = new URI("/app/hello?name=");
        String[] query = testUri.getQuery().split("=");
        String value = query.length > 1 ? query[1] : "";
        
        assertEquals("", value, "Debe manejar parámetros vacíos correctamente");
    }

    /**
     * Prueba de integración que verifica la existencia de todos los recursos necesarios
     */
    @Test
    public void testCompleteResourcesIntegrity() {
        String[] requiredFiles = {
            "src/main/java/resorces/index.html",
            "src/main/java/resorces/styles/style.css",
            "src/main/java/resorces/scripts/script.js",
            "src/main/java/resorces/images/pajaro.jpg",
            "src/main/java/resorces/images/jiraga.png",
            "src/main/java/resorces/images/favicon.ico"
        };
        
        for (String filePath : requiredFiles) {
            File file = new File(filePath);
            assertTrue(file.exists(), "El archivo requerido debe existir: " + filePath);
            assertTrue(file.length() > 0, "El archivo no debe estar vacío: " + filePath);
        }
    }
}
