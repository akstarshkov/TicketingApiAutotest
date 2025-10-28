package lib;

import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Assertions {

    public static void assertResponseCodeEquals(Response Response, int expectedStatusCode){
        assertEquals(expectedStatusCode, Response.statusCode(),"Response code is not as expected");
    }
    public static void assertResponseUrlEquals(Response response, String expectedAnswer){
        assertEquals(expectedAnswer, response.jsonPath().getString("url"),"Response text is not as expected");
    }

    public static void assertResponseTextEqualsErrorMessage(String responseMessage, String expectedAnswer){
        assertEquals(expectedAnswer, responseMessage,"Response text is not as expected");
    }


}
