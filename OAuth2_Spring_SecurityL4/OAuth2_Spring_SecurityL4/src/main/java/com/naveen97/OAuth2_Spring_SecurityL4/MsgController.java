package com.naveen97.OAuth2_Spring_SecurityL4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgController {

	@GetMapping("/")
	public String Wellcome()
	{
		return "welcome in OAuth";
	}
	
	
}
