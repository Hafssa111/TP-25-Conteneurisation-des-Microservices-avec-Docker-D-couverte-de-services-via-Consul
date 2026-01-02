package com.microservices.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/")
    public String home() {
        return "Client Service is running on port: " + port;
    }

    @GetMapping("/clients")
    public String getClients() {
        return "Liste des clients - Service Client";
    }
}
