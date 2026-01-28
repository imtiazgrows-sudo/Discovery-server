package com.mycapstone.mydiscovery;

import com.mycapstone.mydiscovery.services.RegistrationFeignInterface;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableFeignClients
@EnableEurekaServer
public class MydiscoveryApplication {

	public static void main(String[] args) {

		SpringApplication.run(MydiscoveryApplication.class, args);
	}

	@Bean
	public RestTemplate restTemplate(){
		return new RestTemplate();
	}

	/*@Bean
	public RegistrationFeignInterface getRegistrationFeignInterface(){
		return new RegistrationFeignInterface();
	}*/

}
