package com.mycompany.httpserver;

import java.net.*;
import java.io.*;

public class HttpServer {

    private static final String PRINCIPALPATH = "src/main/java/resorces/";

    public static void main(String[] args) throws IOException, URISyntaxException {
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(35000);
        } catch (IOException e) {
            System.err.println("Could not listen on port: 35000.");
            System.exit(1);
        }
        Socket clientSocket = null;

        boolean running = true;

        while (running) {

            try {
                System.out.println("Listo para recibir ...");
                clientSocket = serverSocket.accept();
            } catch (IOException e) {
                System.err.println("Accept failed.");
                System.exit(1);
            }

            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(
                            clientSocket.getInputStream()));
            String inputLine;

            boolean isFirstLine = true;
            URI requestUri = null;

            while ((inputLine = in.readLine()) != null) {

                if (isFirstLine) {
                    // get the URI
                    requestUri = new URI(inputLine.split(" ")[1]);
                    System.out.println("Path: " + requestUri.getPath());
                    isFirstLine = false;
                }
                System.out.println("Received: " + inputLine);
                if (!in.ready()) {
                    break;
                }

            }
            typeRequest(requestUri, out, clientSocket.getOutputStream());
            out.close();
            in.close();
            clientSocket.close();

        }
        serverSocket.close();
    }

    private static void typeRequest(URI requestUri, PrintWriter out, OutputStream imageOut) {
        if (requestUri.getPath().endsWith(".js")) {
            handleJS(requestUri, out);
        } else if (requestUri.getPath().endsWith(".css")) {
            handleCSS(requestUri, out);
        } else if (requestUri.getPath().endsWith(".html") || requestUri.getPath().equalsIgnoreCase("/")) {
            handleHTML(requestUri, out);
        } else if (requestUri.getPath().startsWith("/app/hello")) {
            helloService(requestUri, out);
        } else if (requestUri.getPath().endsWith(".png")
                || requestUri.getPath().endsWith(".jpg") || requestUri.getPath().endsWith(".ico")) {
            try {
                handleImage(requestUri, imageOut);
            } catch (IOException ex) {
                System.getLogger(HttpServer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } else {
            handleNotFound(out);
        }
    }

    private static void handleNotFound(PrintWriter out) {
        String response = "HTTP/1.1 404 Not Found\r\n"
                + "Content-Type: text/plain\r\n"
                + "\r\n"
                + "404 Not Found";
        out.write(response);
    }

    private static void handleJS(URI requestUri, PrintWriter out) {

        String filePath = PRINCIPALPATH + requestUri.getPath();
        File file = new File(filePath);
        if (!file.exists()) {
            handleNotFound(out);
            return;
        }

        String output = "HTTP/1.1 200 OK\n\r"
                + "contente-type: text/javascript\n\r"
                + "\n\r";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output += line + "\n";
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        out.write(output);
    }

    private static void handleCSS(URI requestUri, PrintWriter out) {

        String filePath = PRINCIPALPATH + requestUri.getPath();
        File file = new File(filePath);
        if (!file.exists()) {
            handleNotFound(out);
            return;
        }

        String output = "HTTP/1.1 200 OK\n\r"
                + "contente-type: text/css\n\r"
                + "\n\r";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output += line + "\n";
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        out.write(output);
    }

    private static void handleHTML(URI requestUri, PrintWriter out) {

        String filePath = requestUri.getPath().equalsIgnoreCase("/") ? PRINCIPALPATH + "index.html" : PRINCIPALPATH + requestUri.getPath();
        File file = new File(filePath);
        if (!file.exists()) {
            handleNotFound(out);
            return;
        }

        String output = "HTTP/1.1 200 OK\n\r"
                + "contente-type: text/html\n\r"
                + "\n\r";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output += line + "\n";
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        out.write(output);
    }

    private static void helloService(URI requestUri, PrintWriter out) {
        String response = "HTTP/1.1 200 OK\n\r"
                + "contente-type: application/json\n\r"
                + "\n\r";

        String[] query = requestUri.getQuery().split("=");
        String value = query.length > 1 ? query[1] : "";
        response += "{\"mensaje\": \"Hola " + value + "\"}";

        out.write(response);
    }
    
    /**
     * 
     * @param requestUri
     * @param out
     * @throws IOException 
     */
    private static void handleImage(URI requestUri, OutputStream out) throws IOException{
            
        String filePath = requestUri.getPath().startsWith("/images/") ? PRINCIPALPATH + requestUri.getPath() : PRINCIPALPATH + "images/" + requestUri.getPath();

        File file = new File(filePath);

        if (!file.exists()) {
            PrintWriter outPrinter = new PrintWriter(out, true);
            handleNotFound(outPrinter);
            return;
        }
        
        String extension = requestUri.getPath().substring(requestUri.getPath().lastIndexOf(".") + 1).toLowerCase();

        String output = "HTTP/1.1 200 OK\r\n"
                + "Content-Type: image/" + extension + "\r\n"
                + "Content-Length: " + file.length() + "\r\n"
                + "\r\n";

        try {
            out.write(output.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException ex) {
            System.getLogger(HttpServer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        try (FileInputStream fileInputStream = new FileInputStream(file); BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream)) {

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = bufferedInputStream.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }
    out.flush();
    }

}
