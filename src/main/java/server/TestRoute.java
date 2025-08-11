package server;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class TestRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        from("timer:helloTimer?period=2000") // triggers every 2 seconds
                .transform().constant("Hello World from Apache Camel!") // sets the message body
                .log("${body}"); // logs the message body
    }
}
