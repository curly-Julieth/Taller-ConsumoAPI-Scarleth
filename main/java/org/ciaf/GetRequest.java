package org.ciaf;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

/**
 * Clase encargada de realizar una petición HTTP GET a una API pública.
 * En este caso se consume contenido de la API The Simpsons para obtener citas.
 * La solicitud GET sirve para leer información del servidor.
 */

public class GetRequest {
    /**
     * Método que ejecuta la solicitud GET y muestra la respuesta recibida.
     * No recibe parámetros ni retorna valores, solo imprime el resultado en consola.
     */

    public static void sendGetRequest() {
        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int status = connection.getResponseCode();
            System.out.println("GET - Código de respuesta: " + status);

            // Leer la respuesta
            Scanner scanner = new Scanner(connection.getInputStream());
            while (scanner.hasNext()) {
                System.out.println(scanner.nextLine());
            }
            scanner.close();
            connection.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
