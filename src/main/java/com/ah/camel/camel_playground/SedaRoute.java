package com.ah.camel.camel_playground;

import static org.apache.camel.LoggingLevel.ERROR;
import java.util.Date;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;  
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty; 
import org.apache.camel.Message;
import org.apache.camel.support.DefaultMessage;
import java.util.concurrent.TimeUnit;

@Component
@ConditionalOnProperty(name = "jss.camel.seda.enabled", havingValue = "true", matchIfMissing = true)
public class SedaRoute extends RouteBuilder {

    @Override
    public void configure(){
        from("timer:ping?period=200")
        .process(exchange -> {
            Message message = new DefaultMessage(exchange);
            message.setBody(new Date());
            exchange.setMessage(message);
        })
        .to("seda:weightLifter?multipleConsumers=true");

        from("seda:weightLifter?multipleConsumers=true")
        .to("direct:complexProcess");

        from("direct:complexProcess")
        .log(ERROR,"${body}")
        .process(exchange -> TimeUnit.SECONDS.sleep(2))
        .end();
    }

}
