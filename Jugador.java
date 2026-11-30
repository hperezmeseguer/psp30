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

                while ((mensajes = entrada.readLine()) != null){

                    if (!jugadorIdentificado){

                        if (mensajes.startsWith("HOLA ")){

                            String partes[] = mensajes.split(" ");
                            nombre = partes[1];

                            if (nombre.equals("")){

                                salida.println("ERR Comando no válido");

                            } else {

                                jugadorIdentificado = true;

                                salida.println("OK Hola, " + nombre);
                            }

                        } else {

                            salida.println("ERR Identificate con HOLA");
                        }

                    } else {

                        if (mensajes.equalsIgnoreCase("ADIOS")){
                            
                            salida.println("OK Hasta luego");

                            break;

                        } else if (mensajes.equalsIgnoreCase("RECORD")){

                            salida.println(Server.consultarRecord());

                        } else {

                            int numeroRecibido;

                            try {
                                
                                numeroRecibido = Integer.parseInt(mensajes);

                            } catch (NumberFormatException e){

                                salida.println("ERR Comando no válido");

                                continue;
                            }

                            if (numeroRecibido < 1 || numeroRecibido > 100){

                            salida.println("ERR Comando no válido");

                            continue;
                        }

                            intentos ++;

                            if (numeroRecibido < numSecreto){

                            salida.println("MAYOR");

                       
                            } else if (numeroRecibido > numSecreto) {

                                salida.println("MENOR");

                            } else {

                                Server.actualizarRecord(intentos, nombre);

                                salida.println("ACIERTO en " + intentos + " intentos");

                                break;
                            }

                    }
                }

            }
            
            conexion.close();

        } catch (IOException e){}
    }
}
