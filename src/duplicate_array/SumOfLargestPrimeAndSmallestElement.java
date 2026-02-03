  package duplicate_array;

import java.util.Arrays;

public class SumOfLargestPrimeAndSmallestElement 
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
	public static int smallestPrimeElement(int [] arr)
	{
		int smallest = Integer.MAX_VALUE; // // Start with smallest possible number
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(arr[i]<smallest && checkPrime(arr[i]))
			{
				smallest = arr[i];
			}
		}
		return smallest;
	}
	
	public static int sumOfLargestAndSmallest(int [] arr)
	{
		int smallestPrime = smallestPrimeElement(arr);
		int largestPrime = largestPrimeElement(arr);
		int sum = smallestPrime + largestPrime;
		
		if (smallestPrime == Integer.MAX_VALUE || largestPrime == Integer.MIN_VALUE)
		    return 0;
		
		return sum;
	}
	
	public static void main(String[] args) 
	{
		int [] arr = {9,1,1,7,3,9,5};
		
//		int [] arr = {1,1,1,12,33,39,15};
		System.out.println(Arrays.toString(arr));
		
		
		int largestPrimeEle = largestPrimeElement(arr);
		if (largestPrimeEle==Integer.MIN_VALUE)
			System.out.println("No Prime numbers.....");
		else
			System.out.println("The Largest Prime Element is "+largestPrimeEle);
		
		int smallestPrimeEle = smallestPrimeElement(arr);
		if (smallestPrimeEle==Integer.MAX_VALUE)
			System.out.println("No Prime numbers.....");
		else
			System.out.println("The Smallest Prime Element is "+smallestPrimeEle);
		
		int sum = sumOfLargestAndSmallest(arr);
		if(sum==0)
			System.out.println("No Prime Elements");
		else
			System.out.println("Sum of Smllest Prime and Largest Prime = "+sum);
	}

}
