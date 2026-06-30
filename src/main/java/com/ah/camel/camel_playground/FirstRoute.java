package com.ah.camel.camel_playground;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

//@Component
public class FirstRoute extends RouteBuilder {

   @Override
    public void configure() {
        from("timer:hello?period=3000")       // fires every 3 seconds
            .setBody().constant("Hello, Camel!")
            .to("log:output");               // prints to console
    }
}