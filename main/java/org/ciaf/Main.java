package org.ciaf;

/**
 * Clase principal del proyecto.
 * Ejecuta todas las peticiones HTTP: GET, POST, PUT y DELETE.
 */

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Ejemplo de métodos HTTP con JSONPlaceholder ===");

        GetRequest.sendGetRequest();
        System.out.println("--------Realizando GET--------");

        PostRequest.sendPostRequest();
        System.out.println("------------Realizando POST-------------");

        PutRequest.sendPutRequest();
        System.out.println("----------Realizando PUT------------");

        DeleteRequest.sendDeleteRequest();
        System.out.println("------------Realizando DELETE--------------");

        System.out.println("=== Fin de las peticiones ===");
    }
}
