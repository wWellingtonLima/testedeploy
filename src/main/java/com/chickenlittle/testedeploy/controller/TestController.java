package com.chickenlittle.testedeploy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "Aplicação funcionando 🚀";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}