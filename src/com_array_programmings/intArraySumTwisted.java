package com_array_programmings;

import java.util.Scanner;

public class intArraySumTwisted 
{
	public static int reverseNumber(int num)
	{
		int reverse = 0;
		while(num>0)
		{
			int ld = num % 10;
			reverse = reverse*10 + ld;
			num = num/10;
		}
		return reverse;
	}
	
	public static boolean checkPrime(int num)
	{
		int count =0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
				count++;
		}
		return count==2;
	}
	
	public static void checkTwistedPrime(int num)
	{
		if(checkPrime(num))
		{
			int reverse = reverseNumber(num);
			if(checkPrime(reverse))
				System.out.println(num+" is a Twisted Prime...");
			else
				System.out.println(num+" is not Twisted Prime...");
		}
		else 
		{
			System.out.println(num+" is not Prime number...");
		}
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size..");
		int size = sc.nextInt();
		
		int [] arr = new int[size];
		for(int i = 0;i<=arr.length-1;i++)
		{
			System.out.println("Enter the value of index "+i);
			arr[i]= sc.nextInt();
		}
		
		System.out.print("Elements present in array are ");
		for(int i = 0;i<=arr.length-1;i++)
		{
			System.out.print(arr[i] +" ");
		}
		System.out.println();
		
//		int firstElement = arr[0];
//		int lastElement = arr[arr.length-1];
		
		int sum = arr[0] + arr[arr.length-1];
		System.out.println("Sum of first and last elements is "+sum);
		
		checkTwistedPrime(sum);
	}

}
