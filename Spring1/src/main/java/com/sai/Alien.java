package com.sai;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Alien {
	@Autowired
	private program program; 
	
void run() {
	program.excute();
	System.out.print("hello");
	}
}
