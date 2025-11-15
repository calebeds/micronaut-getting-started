package me.calebeoliveira.hello;

import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

@Controller("/hello")
public class HelloWorldController {

    private final MyService service;

    public HelloWorldController(final MyService service) {
        this.service = service;
    }

    @Get(processes = MediaType.TEXT_PLAIN)
    public String helloWorld() {
        return service.helloFromService();
    }
}
