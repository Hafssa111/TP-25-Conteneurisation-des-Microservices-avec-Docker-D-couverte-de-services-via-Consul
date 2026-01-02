package com.microservices.voiture;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VoitureController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/")
    public String home() {
        return "Voiture Service is running on port: " + port;
    }

    @GetMapping("/voitures")
    public String getVoitures() {
        return "Liste des voitures - Service Voiture";
    }
}
