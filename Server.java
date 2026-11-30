
import java.util.Random;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;


public class Server {

    public Random random;
    public static int record;
    public static String nombreJugadorRecord;

    // Constructor que recibe el objeto Random
    public Server(Random random){

        this.random = random;
        this.record = 0;
        this.nombreJugadorRecord = "";
    }


    // Método que gestiona las conexiones de los jugadores
    public void partida(){

        // Creamos el servidor TCP en el puerto 6000
        try (ServerSocket server = new ServerSocket(6000)){

            // Esperamos continuamente a que se conecten jugadores
            while (true){

                // Aceptamos la conexión de un jugador
                Socket conexion = server.accept();

                // Creamos un hilo para gestionar a ese jugador
                Jugador jugador = new Jugador(conexion, random);

                // Iniciamos el hilo
                jugador.start();
            }

        // Controlamos errores al iniciar el servidor
        } catch (IOException e){

            System.out.println("Error al iniciar el servidor");
        }
    }


    // Método para actualizar el récord
    public static synchronized void actualizarRecord(int intentos, String nombre){

        // Comprobamos si todavía no hay récord o si se ha mejorado
        if (record == 0 || intentos < record){

            record = intentos;
            nombreJugadorRecord = nombre;
        }
    }


    // Método para consultar el récord
    public static synchronized String consultarRecord(){

        // Comprobamos si todavía no hay ningún récord
        if (record == 0){

            return "OK Todavia no hay record";
        }

        // Devolvemos el número de intentos y el nombre del jugador
        return "OK Record: " + record + " intentos (" + nombreJugadorRecord + ")";
    }


    // Método main
    public static void main(String[] args) {

        // Creamos el servidor y le pasamos un objeto Random
        Server server = new Server(new Random());

        // Iniciamos el servidor
        server.partida();
    }

}
