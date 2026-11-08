package software.ulpgc.katas;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import software.ulpgc.katas.adapters.FileUserStore;
import software.ulpgc.katas.adapters.RandomUserReader;
import software.ulpgc.katas.adapters.UserDto;
import software.ulpgc.katas.model.User;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class Main {
    static void main() {
        List<User> users = new RandomUserReader().read(10);
        FileUserStore store = new FileUserStore(new File("users"));
        for (User user : users) {
            store.store(user);
        }
    }
}
