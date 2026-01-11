package com.REST;

import netscape.javascript.JSObject;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public void printStatus(){
        System.out.println("server is running on port 4040.");

    }
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
