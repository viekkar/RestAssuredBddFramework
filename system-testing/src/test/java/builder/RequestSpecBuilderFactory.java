package builder;

import auth.AuthProviderBase;
import auth.BearerTokenProvider;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.aeonbits.owner.ConfigFactory;
import resources.Config;

public class RequestSpecBuilderFactory {
    private static final Config config = ConfigFactory.create(Config.class);
    private static RequestSpecBuilderFactory instance;
    private final RequestSpecification buildAuthSpec;
    private final RequestSpecification dbOperationRequestSpec;
    private final RequestSpecification apiOperationRequestSpec;

    private RequestSpecBuilderFactory() {
        AuthProviderBase tokenProvider = new BearerTokenProvider();
        String token = tokenProvider.getAuthToken();
        this.buildAuthSpec=new RequestSpecBuilder()
                .setBaseUri(config.apiBaseUrl())
                .addHeader("Authorization", "Bearer " + token)
                .build();
        this.dbOperationRequestSpec=new RequestSpecBuilder()
                .setBaseUri(config.dbBaseUrl())
                .addHeader("Content-Type", "text/plain")
                .build();

        this.apiOperationRequestSpec=new RequestSpecBuilder()
                .setBaseUri(config.apiBaseUrl())
                .addHeader("x-api-key", "reqres-free-v1")
                .addHeader("Content-Type", "application/json")
                .build();

    }

    public static RequestSpecBuilderFactory getInstance() {
        if (instance == null) {
            synchronized (RequestSpecBuilderFactory.class) {
                if (instance == null) {
                    instance = new RequestSpecBuilderFactory();
                }
            }
        }
        return instance;
    }

    public RequestSpecification buildAuthSpec(){
        return buildAuthSpec;
    }

    public RequestSpecification dbOperationRequestSpec(){
        return dbOperationRequestSpec;
    }

    public RequestSpecification apiOperationRequestSpec(){
        return apiOperationRequestSpec;
    }


}
