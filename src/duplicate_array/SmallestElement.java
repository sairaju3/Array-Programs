package duplicate_array;

import java.util.Arrays;

public class SmallestElement 
{
	public static int smallestElement(int [] arr)
	{
		int small = arr[0];
		for(int i = 1;i<=arr.length-1;i++)
		{
			if(arr[i]<small)
			{
				small = arr[i];
			}
		}
		return small;
	}
	
	public static void main(String[] args) 
	{
		int [] arr = {9,10,2,54,3,4,5};
		System.out.println(Arrays.toString(arr));
		
		int smallEle = smallestElement(arr);
		System.out.println("The Smallest Element is "+smallEle);
		
	}

}
