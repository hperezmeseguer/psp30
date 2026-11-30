import java.util.Random;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.InputStreamReader;
import java.io.IOException;


public class Server {

    public Random random;
    public int record;
    public String nombreJugadorRecord;

    // Constructor que recibe el objeto Random
    public Server(Random random){

        this.random = random;
        this.record = 0;
        this.nombreJugadorRecord = "";
    }


    // Método que gestiona la partida
    public void partida(){

        // Creamos el servidor TCP en el puerto 6000
        try (ServerSocket server = new ServerSocket(6000)){

            // Esperamos a que se conecte un cliente
            try (Socket conexion = server.accept()){

                // Flujo para recibir mensajes del cliente
                BufferedReader entrada = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
                
                // Flujo para enviar respuestas al cliente
                // El true permite enviar cada mensaje automáticamente
                PrintWriter salida = new PrintWriter(conexion.getOutputStream(), true);
                
                // Generamos un número secreto entre 1 y 100
                numSecreto = random.nextInt(100) + 1;

                // Contador de intentos
                int intentos = 0;

                String mensajes;

                // Leemos los mensajes del cliente mientras siga conectado
                while ((mensajes = entrada.readLine()) != null){

                    // Comprobamos si el cliente quiere terminar la partida
                    if (mensajes.equalsIgnoreCase("adios")){

                        salida.println("OK Hasta luego");

                        break;
                    }

                    int numeroRecibido;

                    // Intentamos convertir el mensaje recibido en un número entero
                    try{

                        // Convertimos el mensaje a int
                        numeroRecibido = Integer.parseInt(mensajes);

                    } catch (NumberFormatException e) {

                        // Si no es un número, enviamos un mensaje de error
                        salida.println("ERR Comando no válido");
                        continue;
                    }

                    // Comprobamos que el número esté entre 1 y 100
                    if (numeroRecibido < 1 || numeroRecibido > 100){

                        salida.println("ERR Comando no válido");
                        continue;
                    }

                    // Aumentamos el contador de intentos válidos
                    intentos ++;

                    // Si el número recibido es menor que el secreto
                    if (numeroRecibido < numSecreto){

                        salida.println("MAYOR");

                    // Si el número recibido es mayor que el secreto
                    } else if (numeroRecibido > numSecreto) {

                        salida.println("MENOR");

                    // Si ninguna condición anterior se cumple, el número es correcto
                    } else {

                        salida.println("Acierto en " + intentos + " intentos");
                    }
                }

            // Controlamos posibles errores durante la comunicación con el cliente
            } catch (IOException e){}

        // Controlamos errores al iniciar el servidor
        } catch (IOException e){

            System.out.println("Error al iniciar el servidor");
        }
    }

    // Método main
    public static void main(String[] args) {

        // Creamos el servidor y le pasamos un objeto Random
        Server server = new Server(new Random());

        // Iniciamos la partida
        server.partida();
    }
    
}
