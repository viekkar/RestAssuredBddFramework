package resources;

import org.aeonbits.owner.Config.Sources;

@Sources({"classpath:config.properties"})
public interface Config extends org.aeonbits.owner.Config {

    @Key("apibase.url")
    @DefaultValue("https://dummyjson.com")
    String apiBaseUrl();

    @Key("dbbase.url")
    @DefaultValue("http://localhost:8080/api/employees")
    String dbBaseUrl();

    @Key("access.token")
    String accessToken();

    @Key("timeout")
    @DefaultValue("30")
    int timeout();
}