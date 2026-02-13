package common.spec.job4j_devops_rest_api_spec;

import com.atlassian.oai.validator.restassured.OpenApiValidationFilter;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

class ApiValidationTest {
    private static final OpenApiValidationFilter validationFilter =
            new OpenApiValidationFilter("/swagger.yaml");
    String json = """
            {
              "first": 1,
              "second": 2
            }
            """;

    @Test
    void testSummariseEndpoint() {
        RestAssured.given()
                .filter(validationFilter)
                .contentType("application/json")
                .body(json)
                .when()
                .post("http://localhost:8080/calc/summarise")
                .then()
                .statusCode(200);
    }
}
