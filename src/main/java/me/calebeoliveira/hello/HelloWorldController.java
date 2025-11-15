package me.calebeoliveira.hello;

import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import jakarta.inject.Inject;

@Controller("/hello")
public class HelloWorldController {

    @Inject
    private HelloWorldService helloWorldService;

    @Get(processes = MediaType.TEXT_PLAIN)
    public String helloWorld() {
        return helloWorldService.helloFromService();
    }
}
