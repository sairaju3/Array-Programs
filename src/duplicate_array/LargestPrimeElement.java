package duplicate_array;

import java.util.Arrays;

public class LargestPrimeElement 
{
	public static boolean checkPrime(int num)
	{
		int count = 0;
		for(int i = 1;i<=num;i++) 
		{
			if(num%i==0)
				count++;
		}
		return count==2;
	}
	
	public static int largestPrimeElement(int [] arr)
	{
		int largest = Integer.MIN_VALUE; // // Start with smallest possible number
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(arr[i]>largest && checkPrime(arr[i]))
			{
				largest = arr[i];
			}
		}
		return largest;
	}
	
	public static void main(String[] args) 
	{
//		int [] arr = {9,1,1,7,3,9,5};
		int [] arr = {1,1,1,12,33,39,15};
		System.out.println(Arrays.toString(arr));
		
		
		int largestEle = largestPrimeElement(arr);
		if (largestEle==Integer.MIN_VALUE)
			System.out.println("No Prime numbers.....");
		else
			System.out.println("The Largest Prime Element is "+largestEle);
		
	}
}
