package org.ciaf;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class TheSimpsons {

    public static void main(String[] args) {
        try {
            // URL de la API (Los Simpsons)
            String url = "https://thesimpsonsapi.com/api/characters/14";

            // Crear la conexión HTTP
            URL apiUrl = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) apiUrl.openConnection();
            connection.setRequestMethod("GET");

            // Leer el código de respuesta
            int status = connection.getResponseCode();
            System.out.println("Código de respuesta: " + status);

            // Leer el contenido de la respuesta
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Mostrar los primeros 500 caracteres de la respuesta (para no saturar consola)
            String result = response.toString();
            System.out.println("\n=== Respuesta parcial de la API ===");
            System.out.println(result.substring(0, Math.min(result.length(), 500)) + "...");
            
            // Cerrar conexión
            connection.disconnect();

        } catch (Exception e) {
            System.out.println("Error al consumir la API: " + e.getMessage());
        }
    }
}
