package org.ciaf;

import java.net.HttpURLConnection;
import java.net.URL;
/**
 * Clase para ejecutar una petición HTTP DELETE.
 * Las solicitudes DELETE sirven para eliminar recursos del servidor.
 */

public class DeleteRequest {
    /**
     * Método que realiza la petición DELETE.
     */

    public static void sendDeleteRequest() {
        try {
            // URL del recurso a eliminar
            URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
            // Abrir conexión HTTP
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            // Establecer el método HTTP como DELETE
            connection.setRequestMethod("DELETE");

            // Obtener el código de respuesta del servidor
            int status = connection.getResponseCode();
            System.out.println("DELETE - Código de respuesta: " + status);

            // Cerrar la conexión
            connection.disconnect();

        } catch (Exception e) {
            // Imprimir la traza de la excepción en caso de error
            e.printStackTrace();
        }
    }
}
