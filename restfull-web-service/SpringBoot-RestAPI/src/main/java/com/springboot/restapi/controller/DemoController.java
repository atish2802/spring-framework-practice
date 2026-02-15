package com.springboot.restapi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DemoController {
	
	@RequestMapping(value="/hello",method = RequestMethod.GET)
	@ResponseBody
	public String hello() {
		return "Rest API is Working" ;
	}

}
