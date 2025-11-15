package me.calebeoliveira.hello;

import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

@Controller("/hello")
public class HelloWorldController {

    private final HelloWorldService helloWorldService;

    public HelloWorldController(final HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    }

    @Get(processes = MediaType.TEXT_PLAIN)
    public String helloWorld() {
        return helloWorldService.helloFromService();
    }
}
