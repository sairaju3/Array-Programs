package split_Array;

import java.util.Arrays;

public class EvenOddSortSplit
{
	public static int evenElementCount(int[] arr)
	{
		int count = 0;
		for(int i =0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
				count++;
		}
		return count;
	}
	
	public static void ascendingArray(int [] arr)
	{
		for (int i = 0;i<=arr.length-1;i++)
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
	
	public static void descendingArray(int [] arr)
	{
		for (int i = 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
			{
				if(arr[i]<arr[j])
				{
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}
	
	
	public static void split(int [] arr)
	{
		int firstArraySize = evenElementCount(arr);
		int secondArraySize = arr.length - firstArraySize;
		
		int [] firstSubArray = new int [firstArraySize];
		int [] secondSubArray = new int [secondArraySize];
		
		int index1 = 0;
		int index2 = 0;
		
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
				firstSubArray[index1++] = arr[i];
			else
				secondSubArray[index2++] = arr[i];
		}
		
		System.out.println("First Sub Array -  Even Elements : "+Arrays.toString(firstSubArray));
		System.out.println("Second Sub Array -  Odd Elements : "+Arrays.toString(secondSubArray));
		
		ascendingArray(firstSubArray);
		descendingArray(secondSubArray);
		
		System.out.println("-------- After Sorting ---------");
		System.out.println("First Sub Array Ascending -  Even Elements : "+Arrays.toString(firstSubArray));
		System.out.println("Second Sub Array Descending -  Odd Elements : "+Arrays.toString(secondSubArray));
		
	}
	
	public static void main(String[] args)
	{
		int []  arr = {6,7,1,4,5,3,8,9,2};
		System.out.println("Given Array : "+Arrays.toString(arr));
		
		split(arr);	
	}

}
