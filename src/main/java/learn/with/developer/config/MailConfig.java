package learn.with.developer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
//@PropertySource({"classpath:notification.properties"})
public record MailConfig(String server, String host, int port) {

    public MailConfig(
    @Value("${mail.server}") String server,
    @Value("${mail.host}") String host,
    @Value("${mail.port}") int port) {
        this.server = server;
        this.host = host;
        this.port = port;
    }
}
