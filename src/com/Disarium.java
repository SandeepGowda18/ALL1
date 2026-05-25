 package com;

import java.util.Scanner;

public class Disarium {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
			System.out.println("enter a number:");
			int n=sc.nextInt(),count=0,temp=n,org=n;
			while(n>0) {
				count++;
				n/=10;
			}
			System.out.println(count);
			int sum=0;
			while(temp!=0) {
				int power=1,di=temp%10;
				for(int i=1;i<count;i++) {
					power=power*di;
				}
				count--;
				sum=sum+power;
				temp/=10;
			}
			System.out.println(org==sum?"disarium num":"not a disarium");
			
			
		}

	}
