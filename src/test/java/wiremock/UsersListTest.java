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

public class UsersListTest extends AbsBaseWiremock {
  //Тест получения списка всех пользователей по endpoint /user/get/all
  @Test
  public void getUsersList() throws IOException, InterruptedException {
    Map<String, String> usersList = new HashMap<>();
    usersList.put("name", "Test user");
    usersList.put("course", "QA");
    usersList.put("email", "test@test.test");
    usersList.put("age", "23");

    //регистрируем stub и конфигурируем его ответ для эндпоинта /user/get/all
    wiremock.stubFor(get(urlMatching("/user/get/all"))
        .willReturn(aResponse()
            .withStatus(200)
            .withHeader("Content-Type", "application/json")
            .withBody(usersList.toString())
        )
    );

    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("http://localhost:" + wiremock.getPort() + "/user/get/all"))
        .GET()
        .build();

    HttpClient client = HttpClient.newHttpClient();
    String resp = client.send(request, HttpResponse.BodyHandlers.ofString()).body();

    assertTrue(resp.contentEquals(usersList.toString()));
  }

}
