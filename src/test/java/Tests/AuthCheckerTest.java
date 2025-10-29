package Tests;

import Core.BaseTestCase;
import Helpers.DataHelper;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import lib.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Ticketing API Auth")
@Feature("Проверка прав авторизации при создании тикета")

public class AuthCheckerTest extends BaseTestCase {

    @ParameterizedTest(name = "Авторизация: {1}")
    @MethodSource("Helpers.DataHelper#getLoginAuth")
    @Description("Проверка, что API проверяет права пользователя")
    @DisplayName("Проверка авторизации.")




    public void loginAuthForCreateTicket(String login, String description){

        Map<String, Object> requestBody = DataHelper.getBaseBody();
        this.sessionId = loginAndGetSession(login,"1");

        Response response = postRequest(requestBody);

        // достаём значение ключа "error"
        String message = getMessage(response,"error");

        // получаем statusCode запроса
        int statusCode = response.getStatusCode();


        if (statusCode == 401){
            Assertions.assertResponseTextEqualsErrorMessage(message,"Authentication required");
        } else if (statusCode == 500){
            Assertions.assertResponseTextEqualsErrorMessage(message,"Failed data deserialization");
        } else {
            Assertions.assertResponseCodeEquals(response,200);
        }


    }


}
