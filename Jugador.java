import java.util.Random;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.InputStreamReader;
import java.io.IOException;

public class Jugador extends Thread {

    public Socket conexion;
    public Random random;
    public int numSecreto;
    public int intentos;
    public String nombre;
    
    public Jugador(Socket conexion, Random random){

        this.conexion = conexion;
        this.random = random;
        this.numSecreto = random.nextInt(100) + 1;
        this.intentos = 0;
        this.nombre = "";
    }

        public void run(){

            try{

                BufferedReader entrada = new BufferedReader(new InputStreamReader(conexion.getInputStream()));

                PrintWriter salida = new PrintWriter(conexion.getOutputStream(), true);

                String mensajes;
                boolean jugadorIdentificado = false;

            } catch ()
        }
    
    
}
