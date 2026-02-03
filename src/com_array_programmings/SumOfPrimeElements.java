package com_array_programmings;

////WAP TO FIND THE sum OF ALL Prime ELEMENTS


public class SumOfPrimeElements 
{
	public static boolean checkPrime(int ele)
	{
		int count = 0;
		for(int i =1;i<=ele;i++)
		{
			if(ele%i==0)
				count++;
		}
		return count==2;
	}
	
	public static int sumOfPrimeElements(int [] arr)
	{
		int sum =0;
		for(int i =0;i<=arr.length-1;i++)
		{
							//			int ele = arr[i];
			if(checkPrime(arr[i]))   //if(checkPrime(ele))
			{
				sum = sum +arr[i];
			}
		}
		return sum;
	}
	
	public static void main(String[] args) 
	{
		int arr [] = {1,2,3,4,5,6,7};
		int sum = sumOfPrimeElements(arr);
		System.out.println("Sum of All Prime Elements in array : "+sum);
	}
}
