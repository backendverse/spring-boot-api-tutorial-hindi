package learn.with.developer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
//@PropertySource(
//        {"classpath:thirdparty.properties"})
public record ThirdPartyConfig(
        String serverUrl, String serverTokenSource) {


    public ThirdPartyConfig
    (@Value("${server.url}") String serverUrl,
    @Value("${server.tokenSource}") String serverTokenSource) {
        this.serverUrl = serverUrl;
        this.serverTokenSource = serverTokenSource;
    }
}
