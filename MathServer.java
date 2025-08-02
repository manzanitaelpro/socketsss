import java.io.*; 
import java.net.*; 
import java.util.ArrayList; 
 
public class MathServer { 
 
    public static final int PORT = 5000; 
 
    public static void main(String[] args) { 
        System.out.println("Servidor corriendo ..."); 
 
        try (ServerSocket serverSocket = new ServerSocket(PORT)) { 
            Socket clientSocket = serverSocket.accept(); 
            System.out.println("Cliente conectado."); 
            handleClient(clientSocket); 
        } catch (IOException e) { 
            e.printStackTrace(); 
        } 
    } 
 
    private static void handleClient(Socket socket) { 
        try ( 
            BufferedReader in = new BufferedReader(new 
InputStreamReader(socket.getInputStream())); 
            PrintWriter out    = new PrintWriter(socket.getOutputStream(), true) 
        ) { 
            // 1) Mandar menú 
            System.out.println("Mandando menú ..."); 
            String[] menu = { 
                "Elija la operación que desea realizar:", 
                "1.- suma de números", 
                "2.- seno de un número", 
                "3.- coseno de un número", 
                "4.- raíz cuadrada de un número", 
                "5.- elevar una base a una potencia", 
                "ENDMENU" 
            }; 
            for (String line : menu) { 
                out.println(line); 
            } 
 
            // 2) Recibir opción 
            System.out.println("Recibiendo opción elegida ..."); 
            int option = Integer.parseInt(in.readLine()); 
            System.out.println("La opción elegida es: " + option); 
 
            double result = 0; 
            switch (option) { 
                case 1: 
                    // Suma de n números 
                    System.out.println("Procesando suma ..."); 
                    int count = Integer.parseInt(in.readLine()); 
                    ArrayList<Double> nums = new ArrayList<>(); 
                    for (int i = 0; i < count; i++) { 
                        double v = Double.parseDouble(in.readLine()); 
                        nums.add(v); 
                    } 
                    System.out.print("Sumando valores: "); 
                    for (int i = 0; i < nums.size(); i++) { 
                        System.out.print(nums.get(i)); 
                        if (i < nums.size() - 1) System.out.print(" + "); 
                        result += nums.get(i); 
                    } 
                    System.out.println(" = " + result); 
                    break; 
 
                case 2: 
                    // Seno 
                    System.out.println("Procesando seno ..."); 
                    double angleSin = Double.parseDouble(in.readLine()); 
                    result = Math.sin(Math.toRadians(angleSin)); 
                    System.out.println("Calculando seno de " + angleSin + "° = " + result); 
                    break; 
 
                case 3: 
                    // Coseno 
                    System.out.println("Procesando coseno ..."); 
                    double angleCos = Double.parseDouble(in.readLine()); 
                    result = Math.cos(Math.toRadians(angleCos)); 
                    System.out.println("Calculando coseno de " + angleCos + "° = " + result); 
                    break; 
 
                case 4: 
                    // Raíz cuadrada 
                    System.out.println("Procesando raíz cuadrada ..."); 
                    double value = Double.parseDouble(in.readLine()); 
                    if (value < 0) { 
                        System.out.println("Valor negativo, no es posible calcular raíz cuadrada."); 
                        out.println("ERROR: número negativo"); 
                        socket.close(); 
                        return; 
                    } 
                    result = Math.sqrt(value); 
                    System.out.println("Calculando raíz cuadrada de " + value + " = " + result); 
                    break; 
 
                case 5: 
                    // Potencia 
                    System.out.println("Procesando potencia ..."); 
                    double base = Double.parseDouble(in.readLine()); 
                    double exp  = Double.parseDouble(in.readLine()); 
                    result = Math.pow(base, exp); 
                    System.out.println("Calculando " + base + " elevado a " + exp + " = " + result); 
                    break; 
 
                default: 
                    System.out.println("Opción no válida."); 
                    out.println("ERROR: opción no válida"); 
                    socket.close(); 
                    return; 
            } 
 
            // 3) Enviar respuesta 
            System.out.println("Enviando respuesta ..."); 
            out.println(result); 
 
            socket.close(); 
            System.out.println("Conexión finalizada."); 
 
        } catch (IOException e) { 
            e.printStackTrace(); 
        } 
    } 
}