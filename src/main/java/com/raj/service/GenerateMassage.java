package com.raj.service;

import java.time.LocalTime;

import org.springframework.stereotype.Service;

@Service
public class GenerateMassage {
	
	public String showMassage() {
		int hour = LocalTime.now().getHour();
		
		if(hour >=6 && hour<12) {
			return "Good Morning";
		}
		else if(hour >=12 && hour<18) {
			return "Good Afternoon";
		}
		else if(hour >=18 && hour<22) {
			return "Good Evening";
		}
		else {
			return "Good Night";
		}
		
	}
}
