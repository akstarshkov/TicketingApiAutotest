package Tests;

import io.qameta.allure.*;
import io.restassured.response.Response;
import Core.BaseTestCase;
import lib.Assertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import Helpers.DataHelper;
import java.util.Map;

@Epic("Ticketing API")
@Feature("Создание тикета")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)//анотация помогает создавать одну сессию на все тесты данного класса

public class CreateTicketTest extends BaseTestCase {


    @BeforeAll
    public void getSessionId(){
        //Получаем сессию пользователя
        this.sessionId = loginAndGetSession("as2","1");
    }

    @ParameterizedTest(name = "Создание тикета для: {1}")
    @MethodSource("Helpers.DataHelper#modeTypeProvider")
    @DisplayName("Проверка создания тикета с различными modeType")
    @Description("Проверка, что API корректно создаёт тикеты для разных значений поля 'mode'")

    public void createTicket(String modeType, String displayName){

        Map<String, Object> requestBody = DataHelper.getBaseBody();

        //Добавляем в mode каждый тип
        requestBody.put("mode", modeType);

        Response response = postRequest(requestBody);

        //Проверяем наличие ключа
        int expectedCode = modeType.isEmpty() ? 400 : 200;
        Assertions.assertResponseCodeEquals(response, expectedCode);

    }

    @ParameterizedTest(name = "Отсутствует обязательное поле: {0}")
    @ValueSource(strings = {
            "coefficientFormationMethod",
            "feedSource",
            "matchStateFormationMethod"
    })
    @DisplayName("Проверка 400 при отсутствии обязательного поля в теле запроса")
    @Description("Проверяет, что API возвращает 400 при удалении обязательного поля")
    public void checkRequiredFieldMissing(String missingField){

        Map<String, Object> requestBody = DataHelper.getBaseBody();

        // Удаляем обязательное поле
        requestBody.remove(missingField);

        //Делаем запрос
        Response response = postRequest(requestBody);

        Assertions.assertResponseCodeEquals(response,400);
    }

    @Test
    @DisplayName("Некорректный формат данных")
    @Description("Проверяет, что при некорректном типе данных возвращается 400 Bad Request")
    public void returnBadRequestForInvalidDataFormat(){
        Map<String, Object> requestBody = DataHelper.getBaseBody();

        //Изменяем формат ключа на недопустимый
        requestBody.put("eventId","Test");

        //делаем запрос
        Response response = postRequest(requestBody);
        //достаем ключ
        String message = getMessage(response,"error");

        Assertions.assertResponseCodeEquals(response,400);
        Assertions.assertResponseTextEqualsErrorMessage(message,"Bad Request");
    }

    @Test
    @DisplayName("Проверка допустимых категорий обращений для Live")
    @Description("Проверяет, что недопустимые категории для Live вызывают ошибку 400")
    public void validateAllowedCategoriesForLiveTickets(){

        Map<String, Object> requestBody = DataHelper.getBaseBody();

        //Изменяем категорию обращения на недопустимую для Live
        requestBody.put("issueCategory", "invalidEventStartDateTime");

        Response response = postRequest(requestBody);

        String message = getMessage(response,"error");

        Assertions.assertResponseCodeEquals(response,400);
        Assertions.assertResponseTextEqualsErrorMessage(message,"Invalid issueCategory data invalidEventStartDateTime");
    }

    @Test
    @DisplayName("Создание тикета по Prematch без обязательных полей для Live")
    @Description("Проверяет успешное создание тикета Prematch без полей, обязательных только для Live")
    public void createTicketWithoutFieldForLive(){

        Map<String, Object> requestBody = DataHelper.getBaseBody();

        //Удаляем обязательные поля для Live
        requestBody.put("mode","Prematch");
        requestBody.remove("coefficientFormationMethod");
        requestBody.remove("feedSource");
        requestBody.remove("matchStateFormationMethod");

        Response response = postRequest(requestBody);

        String message = getMessage(response,"url");

        Assertions.assertResponseCodeEquals(response,200);
        Assertions.assertResponseUrlEquals(response,message);
    }

}

