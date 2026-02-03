package com_array_programmings;

import java.util.Scanner;

public class EmployeeNames 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array..");
		int size = sc.nextInt();
		
		String [] empNames = new String[size];
		
		for(int i =0;i<=empNames.length-1;i++)
		{
			System.out.println("Enter the employee "+i+" name");
			empNames[i]=sc.next();
		}
		
		System.out.print("[");
		for(int i = 0;i<=empNames.length-1;i++)
		{
			System.out.print(empNames[i]+" ");
		}
		System.out.println("]");
		
	}
}
