package com.playwright.project.PlaywrightFramework;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.jayway.jsonpath.JsonPath;

public class Jsonsample {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		File file = new File("D:\\Studies\\Selenuim_JAVA_Udemy\\workbench2\\PlaywrightFramework\\src\\test\\java\\resources\\TC1.json");
		List<String> token = JsonPath.read(file,"$[*].email");
		System.out.println(token.size());
		for(int i=0;i<token.size();i++) {
			System.out.println(token.get(i));
		}
	}

}
