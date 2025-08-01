package com.nave98.SpringSecurityConsumer.controllerSec;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	    @GetMapping("/")
	    public String getMsg() 
	    {
	        return "Welcome";
	    }

	    @GetMapping("/greet")
	    public String getGreetMsg() 
	    {
	        return "GoodMorning";
	    }
}


