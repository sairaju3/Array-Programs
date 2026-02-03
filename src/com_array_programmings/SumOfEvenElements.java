package com_array_programmings;
//WAP TO FIND THE SUM OF ALL EVEN ELEMENTS
public class SumOfEvenElements
{
	public static int sumOfEven(int [] arr)
	{
		int evenSum = 0;
		for(int i=0;i<=arr.length-1;i++)
		{
			int ele = arr[i];
			if(ele % 2 == 0)
			{
				evenSum = evenSum + ele;
			}
		}
		return evenSum;
	}
	
	public static void main(String[] args) 
	{
		int arr [] = {1,2,3,4,5};
		
		int sum = sumOfEven(arr);
		System.out.println("Sum of even elements in array is "+sum);	
	}

}
