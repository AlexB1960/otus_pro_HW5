package wiremock;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

public class UserScoreTest extends AbsBaseWiremock {
  //Тест оценки пользователя по endpoint /user/get/{id}
  @Test
  public void getUserScore() throws IOException, InterruptedException {
    int id = 1234567;
    Map<String, String> user = new HashMap<>();
    user.put("name", "Test user");
    user.put("score", "78");

    //регистрируем stub и конфигурируем его ответ для эндпоинта /user/get/{id}
    wiremock.stubFor(get(urlMatching("/user/get/\\d+"))
        .willReturn(aResponse()
            .withStatus(200)
            .withHeader("Content-Type", "application/json")
            .withBody(user.toString())
        )
    );

    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("http://localhost:" + wiremock.getPort() + "/user/get/" + id))
        .GET()
        .build();

    HttpClient client = HttpClient.newHttpClient();
    String resp = client.send(request, HttpResponse.BodyHandlers.ofString()).body();

    assertTrue(resp.contentEquals(user.toString()));
  }

}
