package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1") //recurso siempre en plural
@Tag(name = "Demo Controller", description = "Endpoints for Demostration purposes")
public class HelloWorldController {

    @GetMapping("/helloWorld")
    @Operation(summary = " Hello World", description = "Simple Hello World endpoint")
    public String helloWorld() {
        return "Hello world";
    }

    @GetMapping("/helloWorld/{name}")
    @Operation(summary = " Hello World 2", description = "Hello World endpoint with a name parameter")
    public String helloWorld2(@PathVariable String name) {
        return "Hello " + name + "!";
    }
}
