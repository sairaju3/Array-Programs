package com_array_programmings;
//WAP TO FIND THE SUM OF ALL ELEMENTS IN ARRAY
public class sumOfTheArrayElements 
{
	public static int sumOfElements(int[] arr) 
	{
		int sum = 0;
		for (int i = 0; i <= arr.length - 1; i++) 
		{
			int ele = arr[i];
			sum = sum + ele; // sum = sum + arr[i];
		}
		return sum;
	}

	public static void main(String[] args) 
	{
		int[] arr = { 1, 2, 3, 4, 5 };

		int sum = sumOfElements(arr);
		System.out.println("Sum of the Array Elements : " + sum);
	}
}
