package com.goolge.Thirdparyapi_fetch.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.goolge.Thirdparyapi_fetch.Service.UserService;
import com.goolge.Thirdparyapi_fetch.dto.User;

@RestController
public class UserController {
	@Autowired
	UserService userService;
	
	@GetMapping("/users")
	public User getUser() {
		return userService.getUser();
	}
	

}
