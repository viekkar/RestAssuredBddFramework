package builder;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.*;

public class ResponseSpecBuilderFactory {

    private static ResponseSpecBuilderFactory instance;

    private final ResponseSpecification defaultSpec200;
    private final ResponseSpecification spec201Created;
    private final ResponseSpecification dbOperationResponse;

    private ResponseSpecBuilderFactory() {
        this.defaultSpec200 = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .build();

        this.spec201Created = new ResponseSpecBuilder()
                .expectStatusCode(201)
                .expectContentType("application/json")
                .expectBody("id", notNullValue())
                .expectBody("createdAt", notNullValue())
                .build();

        this.dbOperationResponse = new ResponseSpecBuilder()
                .build(); // Customize this as needed
    }

    public static ResponseSpecBuilderFactory getInstance() {
        if (instance == null) {
            instance = new ResponseSpecBuilderFactory();
        }
        return instance;
    }

    public ResponseSpecification getDefaultSpec200() {
        return defaultSpec200;
    }

    public ResponseSpecification getSpec201Created() {
        return spec201Created;
    }

    public ResponseSpecification getDbOpearationResponse() {
        return dbOperationResponse;
    }
}
