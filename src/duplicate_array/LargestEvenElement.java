package duplicate_array;

import java.util.Arrays;

public class LargestEvenElement 
{
	public static int largestEvenElement(int [] arr)
	{
		int largest = Integer.MIN_VALUE; // // Start with smallest possible number
		
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(arr[i]>largest && arr[i]%2==0)
			{
				largest = arr[i];
			}
		}
		return largest;
	}
	
	public static void main(String[] args) 
	{
		int [] arr = {9,1,1,7,3,9,5};
		System.out.println(Arrays.toString(arr));
		
		
		int largestEle = largestEvenElement(arr);
		if (largestEle==Integer.MIN_VALUE)
			System.out.println("No even numbers.....");
		else
			System.out.println("The Largest even Element is "+largestEle);
		
	}

}
