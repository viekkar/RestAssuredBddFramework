package base;

import builder.RequestSpecBuilderFactory;
import builder.ResponseSpecBuilderFactory;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseTest {
    protected RequestSpecification requestSpec;
    protected RequestSpecification apiRequestSpec;
    protected RequestSpecification dbRequestSpec;
    protected ResponseSpecification apiResponseSpec;
    protected ResponseSpecification dbResponseSpec;

    public BaseTest() {
        RequestSpecBuilderFactory requestSpecBuilderFactory = RequestSpecBuilderFactory.getInstance();
        ResponseSpecBuilderFactory responseSpecBuilderFactory = ResponseSpecBuilderFactory.getInstance();

        this.requestSpec = requestSpecBuilderFactory.buildAuthSpec();
        this.apiRequestSpec = requestSpecBuilderFactory.apiOperationRequestSpec();
        this.dbRequestSpec = requestSpecBuilderFactory.dbOperationRequestSpec();
        this.apiResponseSpec = responseSpecBuilderFactory.getDefaultSpec200();
        this.dbResponseSpec = responseSpecBuilderFactory.getDbOpearationResponse();
    }
}
