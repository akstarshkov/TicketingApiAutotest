package Helpers;

import org.junit.jupiter.params.provider.Arguments;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class DataHelper  {

    //Дефолтное тело запроса
    public static Map<String, Object> getBaseBody() {
        Map<String, Object> body = new HashMap<>();
        body.put("issueCategory", "invalidCoeff");
        body.put("eventId", 0);
        body.put("mode", "Live");
        body.put("sportType", "string");
        body.put("eventName", "string");
        body.put("eventPath", "string");
        body.put("allCost", 0);
        body.put("description", "string");
        body.put("autofillType", "string");
        body.put("profitabilityType", "string");
        body.put("coefficientFormationMethod", "Follow");
        body.put("matchStateFormationMethod", "Feed");
        body.put("feedSource", "string");
        body.put("feedSourceDetails", "string");
        return body;
    }

    //Стримы для парметризации тестов создания тикета
    public static Stream<Arguments> modeTypeProvider() {
        return Stream.of(
                Arguments.of("", "не задано"),
                Arguments.of("Prematch", "Prematch"),
                Arguments.of("Live", "Live")
        );
    }

    //Cримы со списком пользователей для авторизации
    public static Stream<Arguments> getLoginAuth() {
        return Stream.of(
                Arguments.of("as", "Неуспешная авторизация. Отсутствуют права пользователя"),
                Arguments.of("as2", "Успешная авторизация"),
                Arguments.of("as3", "Неуспешная авторизация. Отсутствует валидный домен")
        );
    }
}
