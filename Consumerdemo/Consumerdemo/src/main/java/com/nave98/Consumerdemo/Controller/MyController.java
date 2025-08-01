package com.nave98.Consumerdemo.Controller;


import java.util.Base64;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
public class MyController {

    public final String url = "http://localhost:8080/greet";

    @GetMapping("/greetAndHi")
    public String getGreetingByRest() {
        RestTemplate restTemplate = new RestTemplate();
        
        String base64Credential = Base64.getEncoder().encodeToString("user:user@123".getBytes());
        
        HttpHeaders headers = new HttpHeaders();
        headers.add("Authorization", "Basic " + base64Credential);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        
        ResponseEntity<String> greet = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        
        return greet.getBody() + " HI!";
    }

    @GetMapping("/greet")
    public String getGreetingByWebClient() {
        WebClient webClient = WebClient.builder().build();
        
        return webClient.get()
                .uri(url)
                .header("Authorization", "Basic " + Base64.getEncoder().encodeToString("admin:admin@123".getBytes()))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
