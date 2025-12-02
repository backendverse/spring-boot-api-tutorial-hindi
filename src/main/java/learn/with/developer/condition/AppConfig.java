package learn.with.developer.condition;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    @Conditional(CustomCondition.class)
    public FeatureCustomizationService featureCustomizationService() {
        return new FeatureCustomizationService();
    }
}
