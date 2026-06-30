package com.ah.camel.camel_playground;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class FileMoverRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        from("file:/home/adi/ApacheTutorial/tmp")
        .log("Header: ${headers}")
        .log("Body: ${body}")
        .to("file:/home/adi/ApacheTutorial/tmp/processed");
    }

}
