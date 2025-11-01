package com.ibm.spring_boot_rest_api_crud_operation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/user")
@RestController
public class UserController {
	@RequestMapping("/userDetails")
	public String getuser() {
		return "user is HERE";
	}
	
	@GetMapping("/add/{a}/{b}")
	public Integer add(@PathVariable Integer a,@PathVariable Integer b) {
		return a+b;
	}
}
