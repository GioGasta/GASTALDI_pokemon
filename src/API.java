import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API
{
    private final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";
    private HttpClient client = null;

    public API()
    {
        client = HttpClient.newHttpClient();
    }

    public Pokemon getPokemon(String pokeName)
    {
        client = HttpClient.newHttpClient();
        HttpResponse<String> response = null;
        try
        {
            HttpRequest request = HttpRequest.newBuilder()
                                            .GET()
                                            .uri(new URI(BASE_URL + pokeName))
                                            .build();
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        }
        catch (URISyntaxException e)
        {
            System.err.println("Error in creating URI: " + e.getMessage());
            return null;
        }
        catch (IOException | InterruptedException e)
        {
            System.err.println("Error in HTTP request: " + e.getMessage());
            return null;
        }
        if (response.body().equals("Not Found"))
        {
            return null;
        }

        // deserializzazione
        Gson gson = new Gson();

        /*Pokemon pokemon = gson.fromJson(response.body(), Pokemon.class);
        String r = pokemon.id + " " + pokemon.name + " " + pokemon.types.get(0).getType().getName() + " " + pokemon.types.get(1).getType().getName();
        return r;*/

        return gson.fromJson(response.body(), Pokemon.class);
    }
}
