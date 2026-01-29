import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaDivisa {

    public double obtenerTasa(String origen, String destino) {

        String direccion = "https://v6.exchangerate-api.com/v6/ac78774b0fad5601f68b4b63/pair/"
                + origen + "/" + destino;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(direccion))
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();
            Divisa datos = gson.fromJson(response.body(), Divisa.class);
            return datos.conversion_rate();

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error consultando la tasa de cambio", e);
        }
    }
}

