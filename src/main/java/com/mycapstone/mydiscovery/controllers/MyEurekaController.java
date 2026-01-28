package com.mycapstone.mydiscovery.controllers;

import com.mycapstone.mydiscovery.pojos.CustomerPlans;
import com.mycapstone.mydiscovery.pojos.Registration;
import com.mycapstone.mydiscovery.services.RegistrationFeignInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/myeureka")
public class MyEurekaController {

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    RegistrationFeignInterface registrationFeignInterface;


    @Value("${server.port:Unknown}")
    String port;

    @GetMapping("/check")
    public ResponseEntity<String> getEureka() {
        return ResponseEntity.status(202).header("role","admin").body("Eureka service port: " + port);
    }

    @GetMapping("/register")
    public ResponseEntity<CustomerPlans> getRegistration() {

        CustomerPlans customerPlans = registrationFeignInterface.getRegistration();
        System.out.println("In Eureka Controller..." + customerPlans.getMessage());
        return ResponseEntity.status(203).body(customerPlans);
    }

    @Autowired
    private DiscoveryClient discoveryClient;

    @GetMapping("/eureka/services")
    public List<String> getServices() {
        return discoveryClient.getServices();
    }



}
