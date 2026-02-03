package com_array_programmings;
//WAP TO FIND THE PRODUCT OF ARRAY ELEMENTS
public class productOfTheArrayElements 
{
	public static int productOfElements(int[] arr) 
	{
		int prod = 1;
		for (int i = 0; i <= arr.length - 1; i++) 
		{
			int ele = arr[i];
			prod = prod * ele; // prod = prod * arr[i];
		}
		return prod;
	}

	public static void main(String[] args) 
	{
		int[] arr = { 1, 2, 3, 4, 5 };

		int sum = productOfElements(arr);
		System.out.println("Product of the Array Elements : " + sum);
	}
}
