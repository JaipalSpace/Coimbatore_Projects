package com.practice;

import java.util.Scanner;

public class BalancedWord {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the word");
		String word = sc.nextLine();
		
		if(word.length()<2 || !word.matches("[a-zA-Z]+")) {
			System.out.println("Invalid word");
			return;
		}
		
		int mid = word.length()/2;
		String left;
		String right;
		
		if(word.length()%2==0) {
			left = word.substring(0,mid);
			right = word.substring(mid);
		} else {
			left = word.substring(0,mid);
			right = word.substring(mid+1);
		}
		
		
		int leftSum=0;
		int rightSum=0;
		
		for(char ch : left.toCharArray()) {
			leftSum+=ch-'a'+1;
		}
		
		for(char ch : right.toCharArray()) {
			rightSum+=ch-'a'+1;
		}
		
		if(leftSum==rightSum) {
			System.out.println("Balanced word");
		} else {
			System.out.println("Not balanced");
		}
		
	}
}
