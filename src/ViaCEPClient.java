import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ViaCEPClient {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre com um CEP válido (apenas números):");
        String cep = input.nextLine();

        try {
            HttpClient client = HttpClient.newHttpClient();
            //viacep.com.br/ws/58012458/json/
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://viacep.com.br/ws/" + cep + "/json/"))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("status code: " + response.statusCode());
            System.out.println("body: " + response.body());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
