package com.mycapstone.mydiscovery.services;

import com.mycapstone.mydiscovery.pojos.CustomerPlans;
import com.mycapstone.mydiscovery.pojos.Registration;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="REGISTRATION-SERVICE")
public interface RegistrationFeignInterface {

    @GetMapping("/registration/register")
    public CustomerPlans getRegistration();
}
