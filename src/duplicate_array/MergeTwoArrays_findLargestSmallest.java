package duplicate_array;

import java.util.Arrays;

public class MergeTwoArrays_findLargestSmallest
{
	public static int smallestElement(int[] arr) 
	{
		int small = arr[0];
		for (int i = 1; i <= arr.length - 1; i++)
		{
			if (arr[i] < small)
			{
				small = arr[i];
			}
		}
		return small;
	}
	
	public static int largestElement(int [] arr)
	{
		int largest = arr[0];
		for(int i = 1;i<=arr.length-1;i++)
		{
			if(arr[i]>largest)
			{
				largest = arr[i];
			}
		}
		return largest;
	}
	
	public static int[] mergeArray(int[] a,int [] b)
	{
		int [] c = new int[a.length+b.length];
		int index =0;
		
		for(int i = 0;i<=a.length-1;i++)
		{
			c[index++] = a[i];
		}
		
		for(int i = 0;i<=b.length-1;i++)
		{
			c[index++] = b[i];
		}
		
		return c;
	}
	
	
	public static void main(String[] args) 
	{
		int[] arr1 = { 1,2,3,4,5,6 };
		int[] arr2 = { 7,8,10,9,13,11,12};
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		
		int [] mergedArray = mergeArray(arr1, arr2);
		System.out.println(Arrays.toString(mergedArray));

		int largeEle = largestElement(mergedArray);
		int smallEle = smallestElement(mergedArray);
		
		System.out.println("The Smallest Element is " + smallEle);
		System.out.println("The Largest Element is " + largeEle);

	}
}
