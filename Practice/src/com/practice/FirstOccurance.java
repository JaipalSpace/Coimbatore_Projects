package com.practice;

import java.util.Scanner;

public class FirstOccurance {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		
		String sentence = sc.nextLine();
		
		if(!sentence.matches("[a-zA-Z ]+")) {
			System.out.println(sentence+ " is an invalid input");
			return;
		}
		
		System.out.println("Enter the character to be searched");
		String s1 = sc.nextLine();
		
		//char c = s1.charAt(0);
		
		if(!sentence.contains(s1)) {
			System.out.println(s1 + " is not found in the string");
			return;
		}
		
		System.out.println("Enter the character to replace");
		String s2 = sc.nextLine();
		
		System.out.println(sentence.replaceFirst(s1, s2));
	}
}
