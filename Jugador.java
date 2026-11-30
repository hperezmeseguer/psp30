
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

    // Constructor que recibe la conexión y el objeto Random
    public Jugador(Socket conexion, Random random){

        this.conexion = conexion;
        this.random = random;

        // Generamos un número secreto entre 1 y 100
        this.numSecreto = random.nextInt(100) + 1;

        // Inicializamos el contador de intentos y el nombre
        this.intentos = 0;
        this.nombre = "";
    }


    // Método que gestiona la partida de cada jugador
    public void run(){

        try{

            // Flujo para recibir mensajes del cliente
            BufferedReader entrada = new BufferedReader(new InputStreamReader(conexion.getInputStream()));

            // Flujo para enviar respuestas al cliente
            // El true permite enviar cada mensaje automáticamente
            PrintWriter salida = new PrintWriter(conexion.getOutputStream(), true);

            String mensajes;

            // Variable para comprobar si el jugador se ha identificado
            boolean jugadorIdentificado = false;

            // Leemos los mensajes del cliente mientras siga conectado
            while ((mensajes = entrada.readLine()) != null){

                // Comprobamos si el jugador todavía no se ha identificado
                if (!jugadorIdentificado){

                    // El primer mensaje debe comenzar por HOLA
                    if (mensajes.startsWith("HOLA ")){

                        // Separamos el mensaje para obtener el nombre
                        String partes[] = mensajes.split(" ");

                        // Comprobamos que se haya introducido un nombre
                        if (partes.length == 2 && !partes[1].equals("")){

                            // Guardamos el nombre del jugador
                            nombre = partes[1];

                            // Indicamos que el jugador ya está identificado
                            jugadorIdentificado = true;

                            salida.println("OK Hola, " + nombre);

                        } else {

                            salida.println("ERR Comando no válido");
                        }

                    } else {

                        salida.println("ERR Identificate con HOLA");
                    }

                } else {

                    // Comprobamos si el jugador quiere terminar la partida
                    if (mensajes.equalsIgnoreCase("ADIOS")){

                        salida.println("OK Hasta luego");

                        break;

                    // Comprobamos si quiere consultar el récord
                    } else if (mensajes.equalsIgnoreCase("RECORD")){

                        salida.println(Server.consultarRecord());

                    } else {

                        int numeroRecibido;

                        // Intentamos convertir el mensaje recibido en un número entero
                        try{

                            // Convertimos el mensaje a int
                            numeroRecibido = Integer.parseInt(mensajes);

                        } catch (NumberFormatException e){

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
                        intentos++;

                        // Si el número recibido es menor que el secreto
                        if (numeroRecibido < numSecreto){

                            salida.println("MAYOR");

                        // Si el número recibido es mayor que el secreto
                        } else if (numeroRecibido > numSecreto) {

                            salida.println("MENOR");

                        // Si ninguna condición anterior se cumple, el número es correcto
                        } else {

                            // Actualizamos el récord del servidor
                            Server.actualizarRecord(intentos, nombre);

                            salida.println("ACIERTO en " + intentos + " intentos");

                            break;
                        }
                    }
                }
            }

            // Cerramos la conexión del jugador
            conexion.close();

        // Controlamos posibles errores durante la comunicación con el cliente
        } catch (IOException e){}
    }

}
