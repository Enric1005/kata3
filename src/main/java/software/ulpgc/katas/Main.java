package software.ulpgc.katas;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import software.ulpgc.katas.adapters.UserDto;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    static void main() throws IOException, InterruptedException, URISyntaxException {
        URI uri = new URI("https://randomuser.me/api/?results=10");
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .GET()
                .build();
        String json = client.send(request, HttpResponse.BodyHandlers.ofString()).body();
        JsonArray results = JsonParser.parseString(json).getAsJsonObject().getAsJsonArray("results");
        UserDto[] users = new Gson().fromJson(results, UserDto[].class);
        for (UserDto user : users) {
            System.out.println(user.name() + "-" + user.birthday());
        }
    }
}
