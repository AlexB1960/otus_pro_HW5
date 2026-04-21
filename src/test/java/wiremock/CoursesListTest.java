package wiremock;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CoursesListTest extends AbsBaseWiremock {
  //Тест получения списка курсов по endpoint /cource/get/all
  @Test
  public void getCoursesList() throws IOException, InterruptedException {
    String coursesList = "[\n"
        + "{\n"
        + "\"name\": \"QA java\",\n"
        + "\"price\": 15000\n"
        + "},\n"
        + "{\n"
        + "\"name\": \"Java\",\n"
        + "\"price\": 12000\n"
        + "}\n"
        + "]";

    //регистрируем stub и конфигурируем его ответ для эндпоинта /cource/get/all
    wiremock.stubFor(get(urlMatching("/cource/get/all"))
        .willReturn(aResponse()
            .withStatus(200)
            .withHeader("Content-Type", "application/json")
            .withBody(coursesList)
        )
    );

    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("http://localhost:" + wiremock.getPort() + "/cource/get/all"))
        .GET()
        .build();

    HttpClient client = HttpClient.newHttpClient();
    String resp = client.send(request, HttpResponse.BodyHandlers.ofString()).body();

    assertTrue(resp.contentEquals(coursesList));
  }

}
