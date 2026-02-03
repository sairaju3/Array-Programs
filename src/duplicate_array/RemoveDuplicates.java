package duplicate_array;

import java.util.Arrays;

public class RemoveDuplicates 
{
	public static  int countAndRemoveDuplicates(int [] arr)
	{
		int visited = Integer.MIN_VALUE;
		int count = 0;
		
		for(int i =0;i<=arr.length-1;i++)
		{
			if(arr[i]!=visited)
			{
				for(int j=i+1;j<=arr.length-1;j++)
				{
					if(arr[i]==arr[j])
					{
						arr[j] = visited;
						count++;
					}
				}
			}
		}
		return count;
	}
	
	
	
	public static int[] copyNonDuplicateElements(int []arr)
	{
		int visited = Integer.MIN_VALUE;
		int count = countAndRemoveDuplicates(arr);
		int [] newArray = new int [arr.length-count];
		int index =0;
		
		for(int i =0;i<=arr.length-1;i++)
		{
			if(arr[i]!=visited)
			{
				newArray[index++] = arr[i];
			}
		}
		return newArray;
	}
	
	public static void main(String[] args)
	{
		
		int [] arr = {1,5,4,1,4,3,6,1,1};
		System.out.println(Arrays.toString(arr));
		
		
		int [] nonDuplicate = copyNonDuplicateElements(arr);
		System.out.println(Arrays.toString(nonDuplicate));
	}

}
