package com_array_programmings;

import java.util.Scanner;

public class demo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of Array");
		int size = sc.nextInt();
		
		int [] arr = new int[size];
		
		for(int i = 0 ;i<=arr.length-1;i++)
		{
			System.out.println("Enter the value of index "+i);
			arr[i] = sc.nextInt();
		}
		
		System.out.print("[");
		for(int i=0;i<=arr.length-1;i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println("]");
	}

}





