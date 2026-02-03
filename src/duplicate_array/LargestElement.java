package duplicate_array;

import java.util.Arrays;

public class LargestElement 
{
	public static int largestElement(int [] arr)
	{
		int largest = arr[0]; // Assume the first element is the largest
		for(int i = 1;i<=arr.length-1;i++)
		{
			if(arr[i]>largest)
			{
				largest = arr[i];
			}
		}
		return largest;
	}
	
	public static void main(String[] args) 
	{
		int [] arr = {9,1,2,54,3,4,5};
		System.out.println(Arrays.toString(arr));
		
		int largestEle = largestElement(arr);
		System.out.println("The Largest Element is "+largestEle);
		
	}

}
