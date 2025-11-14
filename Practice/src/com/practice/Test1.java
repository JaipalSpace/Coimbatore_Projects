package com.practice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Test1 {
	public static void main(String[] args) {
		String text = "elloH";
		String regex = "^[a-zA-Z]$";
		Pattern pattern = Pattern.compile(regex);
		
		Matcher matcher = pattern.matcher(regex);
		
		boolean isTrue = matcher.matches();
		
		System.out.println(isTrue);
	}
}
