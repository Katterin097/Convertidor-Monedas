import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Scanner;
import com.google.gson.Gson;
/************************************************************
 Sea bienvenido/a al Conversor de Moneda =]

 1) Dólar ==> Peso argentino
 25
 2) Peso argentino ==> Dólar
 3) Dólar ==> Real brasileño
 4) Real brasileño ==> Dólar
 5) Dólar ==> Peso colombiano
 6) Peso colombiano ==> Dólar
 7) Salir

 Elija una opción válida:
 ************************************************************///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {

        Moneda USD = new Moneda(1, "USD");
        Moneda COP = new Moneda(2, "COP");
        Moneda ARS = new Moneda(3, "ARS");
        Moneda BRL = new Moneda(4, "BRL");

        ArrayList<Moneda> monedas = new ArrayList<Moneda>();
        monedas.add(0, USD);
        monedas.add(1, COP);
        monedas.add(2, ARS);
        monedas.add(3, BRL);

        //consulta api

        Scanner entrada = new Scanner(System.in);
        int dato = 0;
        double valor = 0;

        while (dato != 7) {

            System.out.println("\nSea bienvenido/a al Conversor de Moneda =]");
            System.out.println("1) Dólar ==> Peso argentino");
            System.out.println("2) Peso argentino ==> Dólar");
            System.out.println("3) Dólar ==> Real brasileño");
            System.out.println("4) Real brasileño ==> Dólar");
            System.out.println("5) Dólar ==> Peso colombiano");
            System.out.println("6) Peso colombiano ==> Dólar");
            System.out.println("7) Salir");

            System.out.print("Elija una opción: ");
            dato = entrada.nextInt(); // 👈 ACÁ se lee el dato

            if (dato != 7) {
                System.out.println("Usted ingresó: " + dato);

                System.out.println("Ingrese el valor que desea convertir:");
                valor = entrada.nextDouble();

                System.out.println("Su conversion es igual a: " + getValorMoneda(getCodMoneda(dato, monedas)) * valor );

            }
        }

        System.out.println("Programa finalizado. ¡Hasta luego!");
        entrada.close();

    }


    public static ArrayList<String> getCodMoneda(int idMoneda, ArrayList<Moneda> entidadMoneda){
        ArrayList<String> monedas = new ArrayList<String>();

        Moneda moneda = new Moneda();

        switch (idMoneda) {
            case 1:

                monedas.add(0, entidadMoneda.get(0).codMoneda );
                monedas.add(1,  entidadMoneda.get(2).codMoneda);
                break;
            case 2:
                monedas.add(0, entidadMoneda.get(2).codMoneda);
                monedas.add(1, entidadMoneda.get(0).codMoneda);
                break;
            case 3:
                monedas.add(0, entidadMoneda.get(0).codMoneda);
                monedas.add(1, entidadMoneda.get(3).codMoneda);
                break;
            case 4:
                monedas.add(0,entidadMoneda.get(3).codMoneda);
                monedas.add(1, entidadMoneda.get(0).codMoneda);
                break;
            case 5:
                monedas.add(0, entidadMoneda.get(0).codMoneda);
                monedas.add(1, entidadMoneda.get(1).codMoneda);
                break;
            case 6:
                monedas.add(0, entidadMoneda.get(1).codMoneda);
                monedas.add(1, entidadMoneda.get(0).codMoneda);
                break;
            default:

        }
        return monedas;
    }

    public static Double getValorMoneda(ArrayList<String> monedas){
        HttpClient cliente = HttpClient.newHttpClient();
        Double valor;

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/6243356c062b25102da0805d/latest/"+monedas.get(0) ))
                .GET()
                .build();

        try {
            HttpResponse<String> respuesta = cliente.send(
                    solicitud,
                    HttpResponse.BodyHandlers.ofString()
            );

            Gson gson = new Gson();

            ExchangeResponse exchangeResponse = gson.fromJson(respuesta.body(), ExchangeResponse.class);

            System.out.println("Moneda base: " + exchangeResponse.getBase_code());
            System.out.println("Valor USD: " + exchangeResponse.getConversion_rates().get(monedas.get(1)));
            valor = exchangeResponse.getConversion_rates().get(monedas.get(1));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return valor;
    }

}