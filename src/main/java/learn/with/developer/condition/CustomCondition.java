package learn.with.developer.condition;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

public class CustomCondition
        implements Condition {

    @Override
    public boolean matches(
            ConditionContext context,
            AnnotatedTypeMetadata metadata) {

        String featureEnabled = context.getEnvironment().getProperty("customization.feature.enabled");

        return "true".equals(featureEnabled);
    }
}
