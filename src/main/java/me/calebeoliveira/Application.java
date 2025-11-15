package me.calebeoliveira;

import io.micronaut.runtime.Micronaut;
import me.calebeoliveira.hello.HelloMicronautService;
import me.calebeoliveira.hello.HelloWorldService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {

    private static final Logger LOG = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        var context = Micronaut.run(Application.class, args);

        LOG.info("Message from service: {}",
                context.getBean(HelloWorldService.class).helloFromService());

        LOG.info("Message from service: {}",
                context.getBean(HelloMicronautService.class).helloFromService());
    }
}
