package learn.with.developer;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.autoconfigure.condition.*;
import org.springframework.stereotype.Component;

@Component
//@ConditionalOnExpression("${custom-cache-enabled}" +
//        " and ${dynamic-instance}==1")
@ConditionalOnProperty(value = {"dynamic-instance",
        "dynamic-cache-instance"}, havingValue = "1")

public class CustomCache {

    @PostConstruct
    public void initCache() {
        System.out.println("Cache Initialization");
    }
}
