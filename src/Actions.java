import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

interface ActionsService {
    Actions.User findUsers(String username);
}

public class Actions implements ActionsService {

    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public User findUsers(String username) {
        String baseURL = "https://api.github.com/users/";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseURL + username))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            return mapper.readValue(response.body(), User.class);

        } catch (Exception e) {
            System.err.println("Error al realizar la petición: " + e.getMessage());
            return null;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record User(
            String login,
            int id,
            String avatar_url,
            String followers,
            String following
    ) {}
}