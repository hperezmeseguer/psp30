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

            while (true){

                Socket conexion = server.accept();

                Jugador jugador = new Jugador (conexion, random);

                jugador.start();
            }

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
