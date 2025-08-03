package auth;

public class BearerTokenProvider implements AuthProviderBase {

    @Override
    public String getAuthToken() {
        // Replace with actual token logic
        return "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.valid.token.value";
    }
}
