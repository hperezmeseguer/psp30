import java.net.Socket;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;

public class Cliente {

    public void partida(){

        try (Socket conexion = new Socket("localhost", 6000)){

            // Flujo para recibir mensajes del servidor
            BufferedReader entrada = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
            
            // Flujo para mandar mensajes del servidor
            PrintWriter salida = new PrintWriter(conexion.getOutputStream(), true);

            Scanner teclado = new Scanner(System.in);

            //Variable que guarda el mensaje del usuario
            String mensaje = "";

            //Variable que guarda la respuesta del server
            String respuesta = "";

            // Bucle que pregunta al usuario el numero hasta que escriba salir
            while (!respuesta.equalsIgnoreCase("OK Hasta luego") && !respuesta.startsWith("ACIERTO")) {

                System.out.println("Introduce un número entre 1 y 100 (o adios para salir):");
                mensaje = teclado.nextLine();

                // Enviamos el mensaje al servidor
                salida.println(mensaje);

                // Esperamos y leemos la respuesta del servidor
                respuesta = entrada.readLine();

                if (respuesta != null) {

                    System.out.println(respuesta);

                } else {

                    break;
                }
            }

            teclado.close();

        } catch (IOException e){

            System.out.println("Error de conexión con el server");
        }
    }

     public static void main(String[] args) {

        // Creamos el cliente
        Cliente cliente = new Cliente();

        // Iniciamos la partida
        cliente.partida();
    }
}