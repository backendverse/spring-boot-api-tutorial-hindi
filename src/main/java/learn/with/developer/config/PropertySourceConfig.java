package learn.with.developer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource({"classpath:notification.properties",
        "classpath:thirdparty.properties"})
public class PropertySourceConfig {
}
