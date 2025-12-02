package learn.with.developer.config;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class Bootstrap {

    private final MailConfig mailConfig;
    private final ThirdPartyConfig thirdPartyConfig;

    public Bootstrap(MailConfig mailConfig, ThirdPartyConfig thirdPartyConfig
    ) {
        this.mailConfig = mailConfig;
        this.thirdPartyConfig = thirdPartyConfig;
    }

    @PostConstruct
    public void init() {
        System.out.println("\n======================EXTERNAL CONFIG INITIATED======================");

        System.out.format("Mail Host : %s " ,mailConfig.host());

        System.out.format("\nMail Port : %s" ,mailConfig.port());

        System.out.format("\nMail Server : %s" ,mailConfig.server());

        System.out.format("\nThird Part Token Source : %s" ,thirdPartyConfig.serverTokenSource());

        System.out.format("\nThird Part Server URL : %s" ,thirdPartyConfig.serverUrl());

        System.out.println("\n======================EXTERNAL CONFIG COMPLETED======================\n");
    }
}
