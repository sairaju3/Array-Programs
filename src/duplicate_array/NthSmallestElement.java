package duplicate_array;

import java.util.Arrays;
import java.util.Scanner;

public class NthSmallestElement 
{
	public static void ascendingOrder(int [] arr)
	{
		for(int i = 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
			{
				if(arr[i]>arr[j])
				{
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}
	
	public static int[] removeDuplicate(int [] arr)
	{
		int visited  = Integer.MAX_VALUE;
		int count =0;
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(arr[i]!=visited)
			{
				for(int j = i+1;j<=arr.length-1;j++)
				{
					if(arr[i]==arr[j])
					{
						arr[j]=visited;
						count++;						
					}
				}
			}
		}
		
		//create a new array to return array without duplicates
		if(count>0)
		{
			int newArray [] = new int[arr.length-count];
			int index = 0;
			for(int i =0;i<=arr.length-1;i++)
			{
				if(arr[i]!=visited)
				{
					newArray[index++] = arr[i];
				}
			}
			return newArray;
		}
		else
			return arr;
	}
	
	
	public static int samllestElement(int[] arr, int n) 
	{
		int smallest = Integer.MAX_VALUE;
		int[] newArray = removeDuplicate(arr);
		
		if (newArray != null)
		{
			if (n <= newArray.length)
			{
				ascendingOrder(newArray);
				smallest = newArray[n - 1];
			}
		}
		return smallest;
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
//		int [] arr = {2,7,4,8,1,5};
//		int [] arr = {2,7,4,4,8,7,5,1};
//		int [] arr = {2,7,4,8,5,1,0};
		int [] arr = {2,7,4,8,5,1,0,-2,-6,-10};
		System.out.println(Arrays.toString(arr));
		
		System.out.println("Enter the n value");
		int n = sc.nextInt();
		
		int smallest = samllestElement(arr, n);
		if(smallest==Integer.MAX_VALUE)
		{
			System.out.println("No smallest Element found for the given "+n);
		}
		else
		{
			System.out.println("The "+n+"th smallest value : "+smallest);			
		}	
	}
}
