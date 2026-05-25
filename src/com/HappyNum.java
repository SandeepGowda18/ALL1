package com;

import java.util.Scanner;

public class HappyNum {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("enter a number");
	int n=sc.nextInt();
	int r=n;

while(r!=1&&r!=4) {
	int s=0;
	while(r>0){
	int d=r%10;
	s=s+(d*d);
	r=r/10;
	
}
r=s;
}	
System.out.println(n==1?"happy number":"not happy number");
			
			
			
	
}
}
