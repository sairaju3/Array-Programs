package com_array_programmings;
//WAP TO FIND THE PRODUCT OF ALL ODD ELEMENTS
public class ProductOfOddElements 
{
	public static int productOfOdd(int [] arr)
	{
		int product = 1;
		for(int i = 0;i<=arr.length-1;i++)
		{
			int ele = arr[i];
			if(ele % 2 == 1)
			{
				product = product * ele;
			}
		}
		return product;	
	}

	public static void main(String[] args) 
	{
		int arr[] = {1,2,3,4,5};
		int product = productOfOdd(arr);
		System.out.println("The product of Odd Elements in the array is "+product);
		
	}
}
