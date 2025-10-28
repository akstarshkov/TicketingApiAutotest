package Core;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.params.provider.Arguments;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.hasKey;

public class BaseTestCase {
    public int sessionId;
    private static final String baseUri = "http://ticketing-system-service.cur1-testers-ut.svc.kub.mhd.local:8080/rest/api/v1/issue";

    //Создаем валидную сессию
    protected int loginAndGetSession(String login, String password) {
        Map<String, String> authData = new HashMap<>();
        authData.put("login", login);
        authData.put("password", password);

        Response response = RestAssured.given()
                .headers("Content-Type", "application/json")
                .body(authData)
                .post("http://ticketing-system-service.cur1-testers-ut.svc.kub.mhd.local:8080/debug-api/session/odds-login");

        return getSessionId(response, "sessionId");
    }

    //Формируем заголовок с сессией
    protected Map<String, Object> getHeadersWithSession() {
        Map<String, Object> headers = new HashMap<>();

        headers.put("Content-Type", "application/json");
        headers.put("X-Session-Id", this.sessionId);
        return headers;
    }

    //Получаем сессию по ключу
    public int getSessionId(Response Response, String session){
        Response.then().assertThat().body("$",hasKey(session));
        return Response.jsonPath().getInt(session);
    }

    //Формируем дефолтный запрос
    protected RequestSpecification givenSpec() {
        return RestAssured.given()
                .baseUri(baseUri)
                .headers(getHeadersWithSession());
    }

    public String getMessage(Response response,String key) {
        return response.jsonPath().getString(key);
    }

    public Response postRequest(Map<String, Object> body) {
        return givenSpec()
                .body(body)
                .post();
    }

}
