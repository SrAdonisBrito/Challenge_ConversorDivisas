import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) throws IOException, InterruptedException {

        int opcion = 0;
        Scanner lectura = new Scanner(System.in);

        while ( opcion != 7){

            Conversor.mostrarMenu();
            opcion = lectura.nextInt();

            System.out.println("Usted eligio la opcion: " + opcion);

            switch (opcion) {
                case 1:
                    convertir("USD", "ARS", lectura);
                    break;
                case 2:
                    convertir("ARS", "USD", lectura);
                    break;
                case 3:
                    convertir("USD", "BRL", lectura);
                    break;
                case 4:
                    convertir("BRL", "USD", lectura);
                    break;
                case 5:
                    convertir("USD", "COP", lectura);
                    break;
                case 6:
                    convertir("COP", "USD", lectura);
                    break;
                case 7:
                    System.out.println("Gracias por usar la APP");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
                    return;
            }

        }

    }
    private static void convertir(String origen, String destino, Scanner lectura) {
        System.out.print("Ingrese el monto a convertir: ");
        double monto = lectura.nextDouble();

        ConsultaDivisa consulta = new ConsultaDivisa();
        double tasa = consulta.obtenerTasa(origen, destino);

        double resultado = monto * tasa;
        System.out.println("Resultado: " + monto + " " + origen + " = "
                + resultado + " " + destino);
        System.out.println("------------------------------------------------------");
    }

}