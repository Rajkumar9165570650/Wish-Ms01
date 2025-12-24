package com.raj.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.service.GenerateMassage;

@RestController
@RequestMapping("/wish-api")
public class WishApi {
	
	@Autowired
	private GenerateMassage service;
	
	@GetMapping("/wish")
	public ResponseEntity<String> show(){
		String showMassage = service.showMassage();
		return new ResponseEntity<String>(showMassage,HttpStatus.OK);	
	}

}
