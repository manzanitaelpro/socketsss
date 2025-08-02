import java.io.*; 
import java.net.*; 
import java.util.Scanner; 
 
public class MathClient { 
 
    public static final String HOST = "localhost"; 
    public static final int PORT = 5000; 
 
    public static void main(String[] args) { 
        System.out.println("Cliente corriendo ..."); 
 
        try ( 
            Socket socket = new Socket(HOST, PORT); 
            BufferedReader in = new BufferedReader(new 
InputStreamReader(socket.getInputStream())); 
            PrintWriter out    = new PrintWriter(socket.getOutputStream(), true); 
            Scanner scanner    = new Scanner(System.in) 
        ) { 
            // 1) Leer y mostrar menú 
            String line; 
            while (!(line = in.readLine()).equals("ENDMENU")) { 
                System.out.println(line); 
            } 
 
            // 2) Elegir opción y enviarla 
            int option = scanner.nextInt(); 
            out.println(option); 
 
            // 3) Solicitar y enviar valores según la opción 
            switch (option) { 
                case 1: 
                    System.out.print("¿Cuántos números desea sumar? "); 
                    int count = scanner.nextInt(); 
                    out.println(count); 
                    for (int i = 0; i < count; i++) { 
                        System.out.print("Número " + (i + 1) + ": "); 
                        double v = scanner.nextDouble(); 
                        out.println(v); 
                    } 
                    break; 
 
                case 2: 
                case 3: 
                    System.out.print("Ingrese el ángulo en grados: "); 
                    out.println(scanner.nextDouble()); 
                    break; 
 
                case 4: 
                    System.out.print("Ingrese el número (≥ 0): "); 
                    out.println(scanner.nextDouble()); 
                    break; 
 
                case 5: 
                    System.out.print("Ingrese la base: "); 
                    out.println(scanner.nextDouble()); 
                    System.out.print("Ingrese el exponente: "); 
                    out.println(scanner.nextDouble()); 
                    break; 
 
                default: 
                    System.out.println("Opción no válida."); 
                    socket.close(); 
                    return; 
            } 
 
            // 4) Recibir y mostrar resultado 
            String response = in.readLine(); 
            System.out.println("Resultado: " + response); 
 
        } catch (IOException e) { 
            e.printStackTrace(); 
        } 
    } 
}